package types;

/*************************************************************************/
/* The type of an array allocation: new T[e]                             */
/* It is not a real L type. In our grammar, new T[e] only appears on the */
/* right side of := or of a variable initializer, where it is accepted   */
/* by any array type defined over exactly T (spec 2.4).                  */
/*************************************************************************/
public class TypeArrayAlloc extends Type
{
	public Type elementType;

	public TypeArrayAlloc(Type elementType)
	{
		this.name = elementType.name + "[]";
		this.elementType = elementType;
	}
}
