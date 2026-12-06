package ast;

import types.*;

public class AstNewExpSize extends AstNewExp
{
    public AstType type;
    public AstExp exp;

    public AstNewExpSize(int lineNumber, AstType type, AstExp exp)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;
        
        // System.out.print("====================== newExp -> NEW type LBRACK exp RBRACK\n");
        this.type = type;
        this.exp = exp;
    }

    public void printMe()
    {
        // System.out.print("AST NODE NEW EXP ARRAY\n");

        if (type != null) type.printMe();
        if (exp != null) exp.printMe();

        AstGraphviz.getInstance().logNode(
                serialNumber,
                "NEW SIZE");

        if (type != null) AstGraphviz.getInstance().logEdge(serialNumber, type.serialNumber);
        if (exp != null) AstGraphviz.getInstance().logEdge(serialNumber, exp.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student C. new T[e] (spec 2.3) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		Type elemType = type.semantMe();
        if (elemType == null || elemType.isVoid())
            throw semanticError();
        
        Type size_type = exp.semantMe();
        if (size_type == null || !size_type.isInt())
            throw semanticError();
        
        Integer size_val = exp.constIntValue();
        if (size_val != null && size_val <= 0)
            throw semanticError();
        
        return new TypeArrayAlloc(elemType);
    }
}