package types;

/*******************************************************************/
/* The kinds of scopes in L (spec 2.7). The global scope is the    */
/* bottom of the symbol table and has no boundary entry.           */
/*******************************************************************/
public enum ScopeKind
{
	FUNCTION,
	CLASS,
	BLOCK
}
