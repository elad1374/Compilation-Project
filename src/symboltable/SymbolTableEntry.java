package symboltable;

import types.*;

public class SymbolTableEntry
{
	public final String name;
	public final Type type;

	/* null for scope boundary entries */
	public final SymbolKind kind;

	/* The entry entered just before this one (the scope stack) */
	final SymbolTableEntry prevtop;

	SymbolTableEntry(String name, Type type, SymbolKind kind, SymbolTableEntry prevtop)
	{
		this.name = name;
		this.type = type;
		this.kind = kind;
		this.prevtop = prevtop;
	}

	public boolean isBoundary()
	{
		return type instanceof TypeForScopeBoundaries;
	}

	/* An entry describing an inherited class member found during lookup */
	static SymbolTableEntry forMember(TypeClassVarDec m)
	{
		return new SymbolTableEntry(
			m.name,
			m.t,
			m.isMethod() ? SymbolKind.FUNCTION : SymbolKind.VARIABLE,
			null);
	}
}
