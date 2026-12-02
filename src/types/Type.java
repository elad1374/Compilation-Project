package types;

public abstract class Type
{
	/******************************/
	/*  Every type has a name ... */
	/******************************/
	public String name;

	public boolean isClass()    { return false; }
	public boolean isArray()    { return false; }
	public boolean isFunction() { return false; }

	public boolean isInt()    { return this == TypeInt.getInstance(); }
	public boolean isString() { return this == TypeString.getInstance(); }
	public boolean isVoid()   { return this == TypeVoid.getInstance(); }
	public boolean isNil()    { return this == TypeNil.getInstance(); }
}
