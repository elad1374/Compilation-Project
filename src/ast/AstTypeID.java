package ast;

import types.*;
import symboltable.*;

public class AstTypeID extends AstType 
{
    public String id;

    public AstTypeID(int lineNumber, String id)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;
        
        // System.out.format("====================== type -> ID( %s )\n", id);
        
        this.id = id;
    }

    public void printMe()
    {
        // System.out.format("AST NODE TYPE ID\n");

        AstGraphviz.getInstance().logNode(
                serialNumber,
                String.format("TYPE_ID(%s)", id));
    }

	/*****************************************************************/
	/* Owner: Student A. A type name used in a declaration.          */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		SymbolTableEntry e = SymbolTable.getInstance().find(id);
		if (e == null || e.kind != SymbolKind.TYPE)
		{
			throw semanticError();
		}
		// TODO(A): class and array types must be declared in the global scope (spec 2.1)
		return e.type;
	}
}