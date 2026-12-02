package types;

public class TypeFunction extends Type
{
	/***********************************/
	/* The return type of the function */
	/***********************************/
	public Type returnType;

	/***************************************************/
	/* Types of the parameters, in declaration order   */
	/***************************************************/
	public TypeList params;

	public TypeFunction(Type returnType, String name, TypeList params)
	{
		this.name = name;
		this.returnType = returnType;
		this.params = params;
	}

	@Override
	public boolean isFunction() { return true; }
}
