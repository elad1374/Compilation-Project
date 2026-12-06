package ast;

import symboltable.*;
import types.*;

public class AstStmtReturn extends AstStmt
{
    public AstExp exp; // *can be set to null

    /*******************/
    /*  CONSTRUCTOR(S) */
    /*******************/
    public AstStmtReturn(int lineNumber, AstExp exp)
    {
        /******************************/
        /* SET A UNIQUE SERIAL NUMBER */
        /******************************/
        serialNumber = AstNodeSerialNumber.getFresh();

        this.lineNumber = lineNumber;

        /***************************************/
        /* PRINT CORRESPONDING DERIVATION RULE */
        /***************************************/
        if (exp != null) {
            // System.out.print("====================== stmt -> RETURN exp SEMICOLON\n");
        } else {
            // System.out.print("====================== stmt -> RETURN SEMICOLON\n");
        }

        /*******************************/
        /* COPY INPUT DATA MEMBERS ... */
        /*******************************/
        this.exp = exp;
    }

    public void printMe()
    {
        // System.out.print("AST NODE STMT RETURN\n");

        if (exp != null) exp.printMe();

        AstGraphviz.getInstance().logNode(
                serialNumber,
            "STMT\nRETURN\n");
        
        if (exp != null) AstGraphviz.getInstance().logEdge(serialNumber, exp.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student C. return, uses currentFunction() (spec 2.5) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
        TypeFunction func = SymbolTable.getInstance().currentFunction();
        if (func == null)
            throw semanticError();
        
        if (exp == null) {
            if (func.returnType.isVoid())
                return null;   
            throw semanticError();
        }
        else {
            if (TypeChecks.isAssignable(func.returnType, exp.semantMe()))
                return null;
            throw semanticError();
        }
	}
}