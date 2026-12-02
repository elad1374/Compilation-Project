package symboltable;

import types.*;

/*************************************************************************/
/* The symbol table is a stack of entries. Each scope starts with a      */
/* boundary entry. Lookup walks the stack from the most recent entry     */
/* down to the global scope at the bottom.                               */
/*                                                                       */
/* Class scopes: each member is entered as it is declared, so a member   */
/* can only be used after its definition. Inherited members are not      */
/* entered; when a lookup passes a CLASS boundary, it searches the       */
/* superclass chain before moving on to the global scope (spec 2.7).     */
/*************************************************************************/
public class SymbolTable
{
	private static final String SCOPE_BOUNDARY = "SCOPE-BOUNDARY";

	private SymbolTableEntry top = null;

	/********************************************************/
	/* Enter a type, variable or function into the current  */
	/* scope. Duplicate checks are the caller's job; use    */
	/* findInCurrentScope first.                            */
	/********************************************************/
	public void enter(String name, Type t, SymbolKind kind)
	{
		top = new SymbolTableEntry(name, t, kind, top);
	}

	/****************/
	/* SCOPES       */
	/****************/
	public void beginScope(ScopeKind kind)
	{
		pushBoundary(new TypeForScopeBoundaries(kind, null, null));
	}

	public void beginFunctionScope(TypeFunction func)
	{
		pushBoundary(new TypeForScopeBoundaries(ScopeKind.FUNCTION, func, null));
	}

	public void beginClassScope(TypeClass cls)
	{
		pushBoundary(new TypeForScopeBoundaries(ScopeKind.CLASS, null, cls));
	}

	private void pushBoundary(TypeForScopeBoundaries boundary)
	{
		top = new SymbolTableEntry(SCOPE_BOUNDARY, boundary, null, top);
	}

	/* Pop every entry of the innermost scope, including its boundary */
	public void endScope()
	{
		while (top != null && !top.isBoundary())
		{
			top = top.prevtop;
		}
		if (top != null)
		{
			top = top.prevtop;
		}
	}

	/****************/
	/* LOOKUP       */
	/****************/

	/* The innermost visible declaration of name, or null */
	public SymbolTableEntry find(String name)
	{
		for (SymbolTableEntry e = top; e != null; e = e.prevtop)
		{
			if (e.isBoundary())
			{
				TypeForScopeBoundaries b = (TypeForScopeBoundaries) e.type;
				if (b.kind == ScopeKind.CLASS && b.cls.father != null)
				{
					TypeClassVarDec m = b.cls.father.findMember(name);
					if (m != null) return SymbolTableEntry.forMember(m);
				}
			}
			else if (e.name.equals(name))
			{
				return e;
			}
		}
		return null;
	}

	/* A declaration of name in the innermost scope only, or null */
	public SymbolTableEntry findInCurrentScope(String name)
	{
		for (SymbolTableEntry e = top; e != null && !e.isBoundary(); e = e.prevtop)
		{
			if (e.name.equals(name)) return e;
		}
		return null;
	}

	/* The function or method whose body we are in, or null */
	public TypeFunction currentFunction()
	{
		TypeForScopeBoundaries b = nearestBoundary(ScopeKind.FUNCTION);
		return b == null ? null : b.func;
	}

	/* The class whose declaration we are in, or null */
	public TypeClass currentClass()
	{
		TypeForScopeBoundaries b = nearestBoundary(ScopeKind.CLASS);
		return b == null ? null : b.cls;
	}

	public boolean isGlobalScope()
	{
		for (SymbolTableEntry e = top; e != null; e = e.prevtop)
		{
			if (e.isBoundary()) return false;
		}
		return true;
	}

	private TypeForScopeBoundaries nearestBoundary(ScopeKind kind)
	{
		for (SymbolTableEntry e = top; e != null; e = e.prevtop)
		{
			if (e.isBoundary())
			{
				TypeForScopeBoundaries b = (TypeForScopeBoundaries) e.type;
				if (b.kind == kind) return b;
			}
		}
		return null;
	}

	/**************************************/
	/* USUAL SINGLETON IMPLEMENTATION ... */
	/**************************************/
	private static SymbolTable instance = null;

	protected SymbolTable() {}

	public static SymbolTable getInstance()
	{
		if (instance == null)
		{
			instance = new SymbolTable();
			instance.enterBuiltins();
		}
		return instance;
	}

	/*****************************************************************/
	/* Primitive types and library functions live in the global      */
	/* scope (spec 2.8). int, string and void are keywords, so the   */
	/* lexer never produces them as identifiers.                     */
	/*****************************************************************/
	private void enterBuiltins()
	{
		enter("int",    TypeInt.getInstance(),    SymbolKind.TYPE);
		enter("string", TypeString.getInstance(), SymbolKind.TYPE);
		enter("void",   TypeVoid.getInstance(),   SymbolKind.TYPE);

		enter(
			"PrintInt",
			new TypeFunction(
				TypeVoid.getInstance(),
				"PrintInt",
				new TypeList(TypeInt.getInstance(), null)),
			SymbolKind.FUNCTION);

		enter(
			"PrintString",
			new TypeFunction(
				TypeVoid.getInstance(),
				"PrintString",
				new TypeList(TypeString.getInstance(), null)),
			SymbolKind.FUNCTION);
	}
}
