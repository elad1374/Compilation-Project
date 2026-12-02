package ast;

import types.*;

public abstract class AstNode
{
	/*******************************************/
	/* The serial number is for debug purposes */
	/* In particular, it can help in creating  */
	/* a graphviz dot format of the AST ...    */
	/*******************************************/
	public int serialNumber;
	public int lineNumber;

	/***********************************************/
	/* The default message for an unknown AST node */
	/***********************************************/
	public void printMe()
	{
		// System.out.print("AST NODE UNKNOWN\n");
	}

	/*****************************************************************/
	/* Semantic analysis. Returns the type of an expression or       */
	/* variable, and null for declarations and statements. A node    */
	/* that does not implement it yet fails loudly.                  */
	/*****************************************************************/
	public Type semantMe()
	{
		throw new UnsupportedOperationException("semantMe not implemented: " + getClass().getSimpleName());
	}

	/* Usage: throw semanticError();  reports this node's line */
	protected SemanticErrorException semanticError()
	{
		return new SemanticErrorException(lineNumber);
	}
}
