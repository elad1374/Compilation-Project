package types;

/****************************************************************/
/* One member of a class: a field, or a method when t is a      */
/* TypeFunction.                                                */
/****************************************************************/
public class TypeClassVarDec
{
	public Type t;
	public String name;

	public TypeClassVarDec(Type t, String name)
	{
		this.t = t;
		this.name = name;
	}

	public boolean isMethod() { return t instanceof TypeFunction; }
}
