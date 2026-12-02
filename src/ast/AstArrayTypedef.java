package ast;

import types.*;

public class AstArrayTypedef extends AstDec
{
    public String name;
    public AstType type;

    public AstArrayTypedef(int lineNumber, String name, AstType type)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;
        
        // System.out.format("====================== arrayTypedef -> ARRAY ID( %s ) EQ type LBRACK RBRACK SEMICOLON\n", name);
        
        this.name = name;
        this.type = type;
    }

    public void printMe()
    {
        // System.out.format("AST NODE ARRAY TYPEDEF( %s )\n", name);

        if (type != null) type.printMe();

        AstGraphviz.getInstance().logNode(
                serialNumber,
                String.format("ARRAY TYPEDEF (%s)", name));

        if (type != null) AstGraphviz.getInstance().logEdge(serialNumber, type.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student A. array X = T[] (spec 2.1, 2.3) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		throw new UnsupportedOperationException("TODO(A): AstArrayTypedef.semantMe");
	}
}