package ast;

import symboltable.*;
import types.*;

public class AstStmtWhile extends AstStmt
{
    public AstExp cond;
    public AstStmtList body;

    /*******************/
    /*  CONSTRUCTOR(S) */
    /*******************/
    public AstStmtWhile(int lineNumber, AstExp cond, AstStmtList body)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;
        
        // System.out.print("====================== stmt -> WHILE LPAREN exp RPAREN LBRACE stmtList RBRACE\n");
        this.cond = cond;
        this.body = body;
    }

    public void printMe()
    {
        // System.out.print("AST NODE STMT WHILE\n");

        if (cond != null) cond.printMe();
        if (body != null) body.printMe();

        AstGraphviz.getInstance().logNode(
                serialNumber,
                "STMT\nWHILE");

        if (cond != null) AstGraphviz.getInstance().logEdge(serialNumber, cond.serialNumber);
        if (body != null) AstGraphviz.getInstance().logEdge(serialNumber, body.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student C. while, with a BLOCK scope (spec 2.5, 2.7) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		if (!cond.semantMe().isInt())
            throw semanticError();
        
        SymbolTable.getInstance().beginScope(ScopeKind.BLOCK);
        if (body != null)
            body.semantMe();
        SymbolTable.getInstance().endScope();

        return null;
	}
}