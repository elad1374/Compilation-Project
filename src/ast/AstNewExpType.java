package ast;

import types.*;

public class AstNewExpType extends AstNewExp
{
    public AstType type;

    public AstNewExpType(int lineNumber, AstType type)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;
        
        // System.out.print("====================== newExp -> NEW type\n");
        this.type = type;
    }

    public void printMe()
    {
        // System.out.print("AST NODE NEW EXP TYPE\n");

        if (type != null) type.printMe();

        AstGraphviz.getInstance().logNode(
                serialNumber,
                "NEW TYPE");

        if (type != null) AstGraphviz.getInstance().logEdge(serialNumber, type.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student B. new T for a class (spec 2.2) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
        Type t = this.type.semantMe();
        if (!t.isClass()) throw semanticError();
        return t;
	}
}