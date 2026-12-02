package ast;

import types.*;

public class AstTypeString extends AstType
{
    public AstTypeString(int lineNumber)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;
        // System.out.print("====================== type -> TYPE_STRING\n");
    }

    public void printMe()
    {
        // System.out.print("AST NODE TYPE STRING\n");
        AstGraphviz.getInstance().logNode(serialNumber, "TYPE_STRING");
    }

	@Override
	public Type semantMe()
	{
		return TypeString.getInstance();
	}
}