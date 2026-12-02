package ast;

import types.*;
import symboltable.*;

public class AstVarDec extends AstDec 
{
    public AstType type;
    public String name;
    public AstExp exp;         
    public AstNewExp newExp;   

    /*********************************************************/
    /* varDec ::= type ID SEMICOLON                          */
    /*********************************************************/
    public AstVarDec(int lineNumber, AstType type, String name)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;

        // System.out.format("====================== varDec -> type ID( %s ) SEMICOLON\n", name);
        this.type = type;
        this.name = name;
    }

    /*********************************************************/
    /* varDec ::= type ID ASSIGN exp SEMICOLON               */
    /*********************************************************/
    public AstVarDec(int lineNumber, AstType type, String name, AstExp exp)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;

        // System.out.format("====================== varDec -> type ID( %s ) ASSIGN exp SEMICOLON\n", name);
        this.type = type;
        this.name = name;
        this.exp = exp;
    }

    /*********************************************************/
    /* varDec ::= type ID ASSIGN newExp SEMICOLON            */
    /*********************************************************/
    public AstVarDec(int lineNumber, AstType type, String name, AstNewExp newExp)
    {
        serialNumber = AstNodeSerialNumber.getFresh();
        this.lineNumber = lineNumber;
        
        // System.out.format("====================== varDec -> type ID( %s ) ASSIGN newExp SEMICOLON\n", name);
        this.type = type;
        this.name = name;
        this.newExp = newExp;
    }

    public void printMe()
    {
        // System.out.format("AST NODE VAR DEC( %s )\n", name);

        if (type != null) type.printMe();
        if (exp != null) exp.printMe();
        if (newExp != null) newExp.printMe();

        AstGraphviz.getInstance().logNode(
                serialNumber,
                String.format("VAR DEC (%s)", name));

        if (type != null) AstGraphviz.getInstance().logEdge(serialNumber, type.serialNumber);
        if (exp != null) AstGraphviz.getInstance().logEdge(serialNumber, exp.serialNumber);
        if (newExp != null) AstGraphviz.getInstance().logEdge(serialNumber, newExp.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student A. The declared type (spec 2.1). Also used by  */
	/* AstClassDec for fields.                                       */
	/*****************************************************************/
	public Type semantDeclaredType()
	{
		Type t = type.semantMe();
		// TODO(A): a variable cannot have type void
		return t;
	}

	/*****************************************************************/
	/* Owner: Student A. Checks the initializer, if any, against the */
	/* declared type (spec 2.4). Also used by AstClassDec for fields.*/
	/*****************************************************************/
	public void semantInitializer(Type declared)
	{
		Type init = null;
		if (exp != null)    init = exp.semantMe();
		if (newExp != null) init = newExp.semantMe();
		if (init != null && !TypeChecks.isAssignable(declared, init))
		{
			throw semanticError();
		}
	}

	/*****************************************************************/
	/* Owner: Student A. A global or local variable. Class fields    */
	/* are handled by AstClassDec.                                   */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
		Type t = semantDeclaredType();
		// TODO(A): the name must not be declared already in the current scope (one namespace, spec 2.7)
		semantInitializer(t);
		SymbolTable.getInstance().enter(name, t, SymbolKind.VARIABLE);
		return null;
	}
}