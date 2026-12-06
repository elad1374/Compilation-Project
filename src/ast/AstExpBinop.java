package ast;

import types.*;

public class AstExpBinop extends AstExp
{
	/*****************************************************/
	/* Operator codes: pass one of these as the op value */
	/*****************************************************/
	public static final int PLUS   = 0;
	public static final int MINUS  = 1;
	public static final int TIMES  = 2;
	public static final int DIVIDE = 3;
	public static final int LT     = 4;
	public static final int GT     = 5;
	public static final int EQ     = 6;
	public static final int AND    = 7;
	public static final int OR     = 8;

	public int op;
	public AstExp left;
	public AstExp right;
	
	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstExpBinop(int lineNumber, AstExp left, AstExp right, int op)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		this.lineNumber = lineNumber;

		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		// System.out.print("====================== exp -> exp BINOP exp\n");

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.left = left;
		this.right = right;
		this.op = op;
	}
	
	/*************************************************/
	/* The printing message for a binop exp AST node */
	/*************************************************/
	public void printMe()
	{
		String sop="";
		
		/*********************************/
		/* CONVERT op to a printable sop */
		/*********************************/
		if (op == PLUS)   {sop = "+";}
		if (op == MINUS)  {sop = "-";}
		if (op == TIMES)  {sop = "*";}
		if (op == DIVIDE) {sop = "/";}
		if (op == LT)     {sop = "<";}
		if (op == GT)     {sop = ">";}
		if (op == EQ)     {sop = "=";}
		if (op == AND)    {sop = "and";}
		if (op == OR)     {sop = "or";}
		
		/*************************************/
		/* AST NODE TYPE = AST BINOP EXP */
		/*************************************/
		// System.out.print("AST NODE BINOP EXP\n");

		/**************************************/
		/* RECURSIVELY PRINT left + right ... */
		/**************************************/
		if (left != null) left.printMe();
		if (right != null) right.printMe();
		
		/***************************************/
		/* PRINT Node to AST GRAPHVIZ DOT file */
		/***************************************/
		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("BINOP(%s)",sop));
		
		/****************************************/
		/* PRINT Edges to AST GRAPHVIZ DOT file */
		/****************************************/
		if (left  != null) AstGraphviz.getInstance().logEdge(serialNumber,left.serialNumber);
		if (right != null) AstGraphviz.getInstance().logEdge(serialNumber,right.serialNumber);
	}

	/*****************************************************************/
	/* Owner: Student C. binary operators and = (spec 2.6) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		Type left_type = left.semantMe();
		Type right_type = right.semantMe();
		if (left_type == null || right_type == null)
    		throw semanticError();

		switch (op)
		{
			case EQ:
				if(!TypeChecks.isComparable(left_type, right_type))
					throw semanticError();

				return TypeInt.getInstance();
			
			case PLUS:
				if (left_type.isInt() && right_type.isInt())
					return TypeInt.getInstance();
				else if (left_type.isString() && right_type.isString())
					return TypeString.getInstance();
				else
					throw semanticError();

			case DIVIDE:
				if(!(left_type.isInt() && right_type.isInt()))
					throw semanticError();
				
				Integer right_val = right.constIntValue();
				if (right_val != null && right_val == 0)
					throw semanticError();
				
				return TypeInt.getInstance();

			case MINUS:
			case TIMES: 
			case LT: 
			case GT: 
			case AND: 
			case OR:
				if(!(left_type.isInt() && right_type.isInt()))
					throw semanticError();

				return TypeInt.getInstance();

			default:
				throw semanticError();
		}
	}
}
