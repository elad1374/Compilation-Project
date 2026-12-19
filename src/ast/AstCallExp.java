package ast;

import types.*;
import symboltable.*;

/******************************************************************/
/* EBNF Rule:                                                     */
/* callExp ::= [ var DOT ] ID LPAREN [ exp { COMMA exp } ] RPAREN */
/******************************************************************/

public class AstCallExp extends AstNode
{
    /****************/
    /* DATA MEMBERS */
    /****************/
    public AstVar var;      // Can be null if there is no 'var DOT'
    public String id;
    public AstExpList exps; // Can be null if there are no arguments

    /*******************/
    /*  CONSTRUCTOR(S) */
    /*******************/
    public AstCallExp(int lineNumber, AstVar var, String id, AstExpList exps)
    {
        /******************************/
        /* SET A UNIQUE SERIAL NUMBER */
        /******************************/
        serialNumber = AstNodeSerialNumber.getFresh();
        
        this.lineNumber = lineNumber;

        /***************************************/
        /* PRINT CORRESPONDING DERIVATION RULE */
        /***************************************/
        if (var != null && exps != null) {
            // System.out.format("====================== callExp -> var DOT ID( %s ) LPAREN exps RPAREN\n", id);
        } else if (var != null && exps == null) {
            // System.out.format("====================== callExp -> var DOT ID( %s ) LPAREN RPAREN\n", id);
        } else if (var == null && exps != null) {
            // System.out.format("====================== callExp -> ID( %s ) LPAREN exps RPAREN\n", id);
        } else { // var == null && exps == null
            // System.out.format("====================== callExp -> ID( %s ) LPAREN RPAREN\n", id);
        }

        /*******************************/
        /* COPY INPUT DATA MEMBERS ... */
        /*******************************/
        this.var = var;
        this.id = id;
        this.exps = exps;
    }

    /*********************************************************/
    /* The printing message for a call expression AST node   */
    /*********************************************************/
    public void printMe()
    {
        /***********************************/
        /* AST NODE TYPE = AST CALL EXP    */
        /***********************************/
        // System.out.format("AST NODE CALL EXP( %s )\n", id);

        /***************************************************/
        /* RECURSIVELY PRINT THE VAR AND THE ARGUMENTS...  */
        /***************************************************/
        if (var != null) var.printMe();
        if (exps != null) exps.printMe();

        /***************************************/
        /* PRINT Node to AST GRAPHVIZ DOT file */
        /***************************************/
        AstGraphviz.getInstance().logNode(
                serialNumber,
                String.format("CALL\nEXP\n(%s)", id));

        /****************************************/
        /* PRINT Edges to AST GRAPHVIZ DOT file */
        /****************************************/
        if (var != null) AstGraphviz.getInstance().logEdge(serialNumber, var.serialNumber);
        if (exps != null) AstGraphviz.getInstance().logEdge(serialNumber, exps.serialNumber);
    }

	/*****************************************************************/
	/* f(args) is a function call (Student C), v.f(args) is a method */
	/* call (Student B). Each owner edits only their own method.     */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		return (var == null) ? semantFunctionCall() : semantMethodCall();
	}

	/*****************************************************************/
	/* Owner: Student C. f(args): a global function, or a method of  */
	/* the enclosing class (spec 2.5, 2.7).                          */
	/*****************************************************************/
	private Type semantFunctionCall()
	{
		SymbolTableEntry e = SymbolTable.getInstance().find(id);
		if (e == null || e.kind != SymbolKind.FUNCTION)
		{
			throw semanticError();
		}
		TypeFunction f = (TypeFunction) e.type;
		if (!TypeChecks.argsMatch(f.params, semantArgTypes()))
		{
			throw semanticError();
		}
		return f.returnType;
	}

	/*****************************************************************/
	/* Owner: Student B. v.f(args): a method of v's class or one of  */
	/* its superclasses (spec 2.2).                                  */
	/*****************************************************************/
	private Type semantMethodCall()
	{
		Type t = var.semantMe();
		if (!t.isClass()) throw semanticError();
		TypeClassVarDec member = ((TypeClass) t).findMember(this.id);
		if (member==null || !member.isMethod()) throw semanticError();
		TypeFunction f = (TypeFunction) member.t;
		if (!TypeChecks.argsMatch(f.params, semantArgTypes()))
		{
			throw semanticError();
		}
		return f.returnType;
	}

	/* The types of the arguments in order, or null if there are none */
	private TypeList semantArgTypes()
	{
		return (exps == null) ? null : exps.semantTypes();
	}
}
