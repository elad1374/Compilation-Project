package symboltable;

/*********************************************************************/
/* What a name in the symbol table stands for. All three share one   */
/* namespace (spec 2.7), but a variable of type Father and the class */
/* Father itself both carry the TypeClass Father, so the kind is     */
/* what tells them apart. Class fields are VARIABLE, methods are     */
/* FUNCTION.                                                         */
/*********************************************************************/
public enum SymbolKind
{
	TYPE,
	VARIABLE,
	FUNCTION
}
