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
		if (dst == null || src == null) 
			return false;

		if (dst.isNil() || src.isVoid() || dst.isVoid()) 
			return false;

		if (dst == src) 
			return true;

		if (src.isNil()) 
			return dst.isClass() || dst.isArray();
		
		if (dst.isClass() && src.isClass()) 
			return ((TypeClass) src).isSubclassOf((TypeClass) dst);

		if (dst.isArray() && src instanceof TypeArrayAlloc) 
			return ((TypeArray) dst).elementType == ((TypeArrayAlloc) src).elementType;

		return false;
	}

	/*******************************************************************/
	/* Can a and b be compared with = ? (spec 2.6)                     */
	/*******************************************************************/
	public static boolean isComparable(Type a, Type b)
	{
		if (a == null || b == null) 
			return false;
		if (a.isVoid() || b.isVoid())
			return false;

		if (a.isNil() && b.isNil())
			return true;

		if (a.isNil()) 
			return b.isClass() || b.isArray();
		if (b.isNil()) 
			return a.isClass() || a.isArray();

		if (a == b) 
			return true;

		if (a.isClass() && b.isClass()) 
			return ((TypeClass) a).isSubclassOf((TypeClass) b) || ((TypeClass) b).isSubclassOf((TypeClass) a);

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
