
public class SyntaxErrorException extends RuntimeException
{
    private final int lineNumber;
    public SyntaxErrorException(int lineNumber)
    {
        this.lineNumber = lineNumber;
    }
    public int getLine() 
    {
        return lineNumber;
    }
}