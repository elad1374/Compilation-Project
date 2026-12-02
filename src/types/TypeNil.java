package types;

/*****************************************************************/
/* The type of the literal nil. It is assignable and comparable  */
/* to every class and array type, but not to int or string.     */
/*****************************************************************/
public class TypeNil extends Type
{
	private static TypeNil instance = null;

	protected TypeNil() {}

	public static TypeNil getInstance()
	{
		if (instance == null)
		{
			instance = new TypeNil();
			instance.name = "nil";
		}
		return instance;
	}
}
