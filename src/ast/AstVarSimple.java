package ast;

import types.*;
import symboltable.*;

	/*************************/
	/* USED AS ID CLASS!!!!! */
	/*************************/


public class AstVarSimple extends AstVar
{
	/************************/
	/* simple variable name */
	/************************/
	public String name;
	
	/******************/
	/* CONSTRUCTOR(S) */
	/******************/
	public AstVarSimple(int lineNumber, String name)
	{
		/******************************/
		/* SET A UNIQUE SERIAL NUMBER */
		/******************************/
		serialNumber = AstNodeSerialNumber.getFresh();

		this.lineNumber = lineNumber;
	
		/***************************************/
		/* PRINT CORRESPONDING DERIVATION RULE */
		/***************************************/
		// System.out.format("====================== var -> ID( %s )\n",name);

		/*******************************/
		/* COPY INPUT DATA MEMBERS ... */
		/*******************************/
		this.name = name;
	}

	/**************************************************/
	/* The printing message for a simple var AST node */
	/**************************************************/
	public void printMe()
	{
		/**********************************/
		/* AST NODE TYPE = AST SIMPLE VAR */
		/**********************************/
		// System.out.format("AST NODE SIMPLE VAR( %s )\n",name);

		/*********************************/
		/* Print to AST GRAPHVIZ DOT file */
		/*********************************/
		AstGraphviz.getInstance().logNode(
				serialNumber,
			String.format("SIMPLE\nVAR\n(%s)",name));
	}

	/*****************************************************************/
	/* Owner: Student A. A variable name (spec 2.7).                 */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		SymbolTableEntry e = SymbolTable.getInstance().find(name);
		if (e == null || e.kind != SymbolKind.VARIABLE)
		{
			throw semanticError();
		}
		return e.type;
	}
}
