package types;

/*********************************************************************/
/* A named array type: array IntArray = int[];                       */
/* Every array declaration creates a new TypeArray object, and array */
/* types are compared by identity (==), so two array types defined   */
/* over the same element type are never interchangeable (spec 2.3).  */
/*********************************************************************/
public class TypeArray extends Type
{
	public Type elementType;

	public TypeArray(String name, Type elementType)
	{
		this.name = name;
		this.elementType = elementType;
	}

	@Override
	public boolean isArray() { return true; }
}
