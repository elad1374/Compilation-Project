package types;

/***********************************************************************/
/* Type compatibility rules shared by all AST nodes.                   */
/* Owner: Student C. The minimal versions below handle exact matches   */
/* and throw TODO(C) for the cases that still need the full rules.     */
/***********************************************************************/
public final class TypeChecks
{
	private TypeChecks() {}

	/*******************************************************************/
	/* Can a value of type src be stored in a place of type dst?       */
	/* Used by :=, variable initializers, call arguments and return    */
	/* statements (spec 2.4).                                          */
	/*******************************************************************/
	public static boolean isAssignable(Type dst, Type src)
	{
		if (dst == null || src == null) return false;
		if (dst == src && !dst.isVoid()) return true;

		// TODO(C): nil -> class/array (not int/string), subclass -> superclass,
		//          new T[e] (TypeArrayAlloc) -> array type over exactly T
		if (src.isNil() || src instanceof TypeArrayAlloc || (dst.isClass() && src.isClass()))
		{
			throw new UnsupportedOperationException("TODO(C): TypeChecks.isAssignable for nil / new T[e] / subclasses");
		}
		return false;
	}

	/*******************************************************************/
	/* Can a and b be compared with = ? (spec 2.6)                     */
	/*******************************************************************/
	public static boolean isComparable(Type a, Type b)
	{
		if (a == null || b == null) return false;
		if (a.isVoid() || b.isVoid()) return false;
		if (a == b) return true;

		// TODO(C): nil vs class/array (not int/string), class vs subclass in either direction
		if (a.isNil() || b.isNil() || (a.isClass() && b.isClass()))
		{
			throw new UnsupportedOperationException("TODO(C): TypeChecks.isComparable for nil / subclasses");
		}
		return false;
	}

	/*******************************************************************/
	/* Do the argument types match the parameter types? Same length,   */
	/* and each argument is assignable to its parameter (spec 2.5).    */
	/*******************************************************************/
	public static boolean argsMatch(TypeList params, TypeList args)
	{
		while (params != null && args != null)
		{
			if (!isAssignable(params.head, args.head)) return false;
			params = params.tail;
			args = args.tail;
		}
		return params == null && args == null;
	}
}
