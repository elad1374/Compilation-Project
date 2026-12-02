package ast;

/*******************************************************************/
/* Thrown by semantMe() at the first semantic error. Main catches  */
/* it and writes ERROR(line). Usage inside a node:                 */
/*     throw semanticError();                                      */
/*******************************************************************/
public class SemanticErrorException extends RuntimeException
{
	private final int lineNumber;

	public SemanticErrorException(int lineNumber)
	{
		super("semantic error at line " + lineNumber);
		this.lineNumber = lineNumber;
	}

	public int getLine()
	{
		return lineNumber;
	}
}
