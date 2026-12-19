package ast;

import types.*;
import symboltable.*;

public class AstCField extends AstNode
{
    /****************/
    /* DATA MEMBERS */
    /****************/
    public AstVarDec varDec;   
    public AstFuncDec funcDec; 

    /*********************************************************/
    /* CONSTRUCTOR 1: When the field is a variable (varDec)  */
    /*********************************************************/
    public AstCField(int lineNumber, AstVarDec varDec)
    {
        /******************************/
        /* SET A UNIQUE SERIAL NUMBER */
        /******************************/
        serialNumber = AstNodeSerialNumber.getFresh();

        this.lineNumber = lineNumber;

        /***************************************/
        /* PRINT CORRESPONDING DERIVATION RULE */
        /***************************************/
        // System.out.print("====================== cField -> varDec\n");

        /*******************************/
        /* COPY INPUT DATA MEMBERS ... */
        /*******************************/
        this.varDec = varDec;
        this.funcDec = null;
    }

    /*********************************************************/
    /* CONSTRUCTOR 2: When the field is a method (funcDec)   */
    /*********************************************************/
    public AstCField(int lineNumber, AstFuncDec funcDec)
    {
        /******************************/
        /* SET A UNIQUE SERIAL NUMBER */
        /******************************/
        serialNumber = AstNodeSerialNumber.getFresh();

        this.lineNumber = lineNumber;

        /***************************************/
        /* PRINT CORRESPONDING DERIVATION RULE */
        /***************************************/
        // System.out.print("====================== cField -> funcDec\n");

        /*******************************/
        /* COPY INPUT DATA MEMBERS ... */
        /*******************************/
        this.funcDec = funcDec;
        this.varDec = null;
    }

    /*********************************************************/
    /* The printing message for a class field AST node       */
    /*********************************************************/
    public void printMe()
    {
        /********************************/
        /* AST NODE TYPE = AST CFIELD   */
        /********************************/
        // System.out.print("AST NODE CFIELD\n");

        /*****************************************************/
        /* RECURSIVELY PRINT WHICHEVER MEMBER IS NOT NULL... */
        /*****************************************************/
        if (varDec != null) varDec.printMe();
        if (funcDec != null) funcDec.printMe();

        /***************************************/
        /* PRINT Node to AST GRAPHVIZ DOT file */
        /***************************************/
        AstGraphviz.getInstance().logNode(
                serialNumber,
                "CFIELD");

        /****************************************/
        /* PRINT Edges to AST GRAPHVIZ DOT file */
        /****************************************/
        if (varDec != null) AstGraphviz.getInstance().logEdge(serialNumber, varDec.serialNumber);
        if (funcDec != null) AstGraphviz.getInstance().logEdge(serialNumber, funcDec.serialNumber);
    }

	/*****************************************************************/
	/* Owner: Student B. one class member (spec 2.2) */
	/*****************************************************************/
	@Override
	public Type semantMe()
	{
        TypeClass cls = SymbolTable.getInstance().currentClass();
        if (varDec != null) semantField(cls);
        else semantMethod(cls);
        return null;
	}

    private void semantField(TypeClass cls)
    {
        Type t = this.varDec.semantDeclaredType();
        if(cls.findMember(this.varDec.name)!=null){
            throw semanticError();
        }
        this.varDec.semantInitializer(t);
        SymbolTable.getInstance().enter(this.varDec.name,t,SymbolKind.VARIABLE);
        cls.addMember(this.varDec.name,t);
    }

    private void semantMethod(TypeClass cls)
    {
        TypeFunction t = this.funcDec.semantSignature();
        if (cls.findOwnMember(t.name)!=null){
            throw semanticError();
        }
        TypeClassVarDec member = cls.findMember(t.name);
        if (member!=null && (!member.isMethod() || !sameSignature(t,(TypeFunction) member.t))) {
            throw semanticError();
        }
        SymbolTable.getInstance().enter(this.funcDec.name,t,SymbolKind.FUNCTION);
        cls.addMember(this.funcDec.name,t);
        this.funcDec.semantBody(t);
    }

    private static boolean sameSignature(TypeFunction a, TypeFunction b)
    {
        TypeList a_params = a.params;
        TypeList b_params = b.params;
        if (a.returnType!=b.returnType) return false;
        while (a_params != null && b_params != null)
        {
            if (a_params.head!=b_params.head) return false;
            a_params = a_params.tail;
            b_params = b_params.tail;
        }
        return a_params == null && b_params == null;
    }
}