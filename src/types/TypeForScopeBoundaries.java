package types;

/*********************************************************************/
/* The type stored in a scope boundary entry of the symbol table.    */
/* func is set for FUNCTION scopes (for return statement checks),    */
/* cls is set for CLASS scopes (for inherited member lookup).        */
/*********************************************************************/
public class TypeForScopeBoundaries extends Type
{
	public ScopeKind kind;
	public TypeFunction func;
	public TypeClass cls;

	public TypeForScopeBoundaries(ScopeKind kind, TypeFunction func, TypeClass cls)
	{
		this.name = "SCOPE-BOUNDARY(" + kind + ")";
		this.kind = kind;
		this.func = func;
		this.cls = cls;
	}
}
