package ast;

import types.*;

public class AstStmtAssign extends AstStmt
{
	
	public AstVar var;
	public AstExp exp;
	public AstNewExp newExp;

	/*******************/
	/*  CONSTRUCTOR(S) */
	/*******************/
	public AstStmtAssign(int lineNumber, AstVar var, AstExp exp)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		this.lineNumber = lineNumber;

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		// System.out.print("====================== stmt -> var ASSIGN exp SEMICOLON\n");

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.var = var;
		this.exp = exp;
		this.lineNumber = lineNumber;
	}

	public AstStmtAssign(int lineNumber, AstVar var, AstNewExp newExp)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
		this.lineNumber = lineNumber;
		
        // System.out.print("====================== stmt -> var ASSIGN newExp SEMICOLON\n");
        this.var = var;
        this.newExp = newExp;
    }

	/*********************************************************/
	/* The printing message for an assign statement AST node */
	/*********************************************************/
	public void printMe()
	{
		/********************************************/
		/* AST NODE TYPE = AST ASSIGNMENT STATEMENT */
		/********************************************/
		// System.out.print("AST NODE ASSIGN STMT\n");

		/***********************************/
		/* RECURSIVELY PRINT VAR + EXP ... */
		/***********************************/
		if (var != null) var.printMe();
		if (exp != null) exp.printMe();
		if (newExp != null) newExp.printMe();

		/***************************************/
		/* PRINT Node to AST GRAPHVIZ DOT file */
		/***************************************/
		AstGraphviz.getInstance().logNode(
				serialNumber,
			"ASSIGN\nleft := right\n");
		
		/****************************************/
		/* PRINT Edges to AST GRAPHVIZ DOT file */
		/****************************************/
		if (var != null) AstGraphviz.getInstance().logEdge(serialNumber,var.serialNumber);
		if (exp != null) AstGraphviz.getInstance().logEdge(serialNumber,exp.serialNumber);
		if (newExp != null) AstGraphviz.getInstance().logEdge(serialNumber,newExp.serialNumber);
	}

	/*****************************************************************/
	/* Owner: Student C. x := e (spec 2.4) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		if (exp != null) {
			if (TypeChecks.isAssignable(var.semantMe(), exp.semantMe()))
				return null;
			throw semanticError();
		}
		else { // second constractor -> newExp != null
			if(TypeChecks.isAssignable(var.semantMe(), newExp.semantMe()))
				return null;
			throw semanticError();
		}
	}
}
