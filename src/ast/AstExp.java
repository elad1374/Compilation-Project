package ast;

public abstract class AstExp extends AstNode
{

	/*****************************************************************/
	/* The value of a constant integer expression, or null if this   */
	/* expression is not a constant. Used for array sizes, array     */
	/* subscripts and division by zero (spec 2.3, 2.6).              */
	/*****************************************************************/
	public Integer constIntValue()
	{
		return null;
	}
}