package ast;

import types.*;
import symboltable.*;

/******************************************************************************************/
/* Please note!!!                                                                         */
/* EBNF Rule:                                                                             */
/* funcDec ::= type ID LPAREN [ type ID { COMMA type ID } ] RPAREN LBRACE stmtList RBRACE */
/******************************************************************************************/

public class AstFuncDec extends AstDec
{
    /****************/
    /* DATA MEMBERS */
    /****************/
    public AstType returnType;
    public String name;
    public AstFormalList formals; // The parameter list (can be null if empty)
    public AstStmtList body;

    /*******************/
    /*  CONSTRUCTOR(S) */
    /*******************/
    public AstFuncDec(int lineNumber, AstType returnType, String name, AstFormalList formals, AstStmtList body)
    {
        /******************************/
        /* SET A UNIQUE SERIAL NUMBER */
        /******************************/
        serialNumber = AstNodeSerialNumber.getFresh();

        this.lineNumber = lineNumber;

        /***************************************/
        /* PRINT CORRESPONDING DERIVATION RULE */
        /***************************************/
        if (formals != null) {
            // System.out.format("====================== funcDec -> type ID( %s ) LPAREN formals RPAREN LBRACE stmtList RBRACE\n", name);
        } else {
            // System.out.format("====================== funcDec -> type ID( %s ) LPAREN RPAREN LBRACE stmtList RBRACE\n", name);
        }

        /*******************************/
        /* COPY INPUT DATA MEMBERS ... */
        /*******************************/
        this.returnType = returnType;
        this.name = name;
        this.formals = formals;
        this.body = body;
    }

    /*********************************************************/
    /* The printing message for a function declaration node  */
    /*********************************************************/
    public void printMe()
    {
        /********************************************/
        /* AST NODE TYPE = AST FUNCTION DECLARATION */
        /********************************************/
        // System.out.format("AST NODE FUNC DEC( %s )\n", name);

        /*******************************************************/
        /* RECURSIVELY PRINT RETURN TYPE, FORMALS, AND BODY... */
        /*******************************************************/
        if (returnType != null) returnType.printMe();
        if (formals != null) formals.printMe();
        if (body != null) body.printMe();

        /***************************************/
        /* PRINT Node to AST GRAPHVIZ DOT file */
        /***************************************/
        AstGraphviz.getInstance().logNode(
                serialNumber,
                String.format("FUNC\nDEC\n(%s)", name));

        /****************************************/
        /* PRINT Edges to AST GRAPHVIZ DOT file */
        /****************************************/
        if (returnType != null) AstGraphviz.getInstance().logEdge(serialNumber, returnType.serialNumber);
        if (formals != null) AstGraphviz.getInstance().logEdge(serialNumber, formals.serialNumber);
        if (body != null) AstGraphviz.getInstance().logEdge(serialNumber, body.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student A. The function's type: its return type and    */
	/* its parameter types in order. Also used by AstClassDec for    */
	/* methods.                                                      */
	/*****************************************************************/
	public TypeFunction semantSignature()
	{
		Type ret = returnType.semantMe();
		return new TypeFunction(ret, name, semantParamTypes(formals));
	}

	private static TypeList semantParamTypes(AstFormalList list)
	{
		if (list == null) return null;
		Type t = list.head.type.semantMe();
		// TODO(A): a parameter cannot have type void (throw list.head.semanticError())
		return new TypeList(t, semantParamTypes(list.tail));
	}

	/*****************************************************************/
	/* Owner: Student A. Analyzes the body in a new function scope   */
	/* that holds the parameters. Also used by AstClassDec.          */
	/*****************************************************************/
	public void semantBody(TypeFunction f)
	{
		SymbolTable table = SymbolTable.getInstance();
		table.beginFunctionScope(f);
		TypeList t = f.params;
		for (AstFormalList it = formals; it != null; it = it.tail, t = t.tail)
		{
			// TODO(A): two parameters cannot have the same name
			table.enter(it.head.name, t.head, SymbolKind.VARIABLE);
		}
		if (body != null) body.semantMe();
		table.endScope();
	}

	/*****************************************************************/
	/* Owner: Student A. A global function. Methods are handled by   */
	/* AstClassDec.                                                  */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		TypeFunction f = semantSignature();
		// TODO(A): the name must not be declared already in the global scope (incl. PrintInt, PrintString)
		/* Entered before the body, so the function can call itself */
		SymbolTable.getInstance().enter(name, f, SymbolKind.FUNCTION);
		semantBody(f);
		return null;
	}
}
