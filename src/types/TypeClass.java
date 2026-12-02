package types;

import java.util.ArrayList;
import java.util.List;

public class TypeClass extends Type
{
	/*********************************************************************/
	/* If this class does not extend a father class this should be null  */
	/*********************************************************************/
	public TypeClass father;

	/*******************************************************/
	/* Fields and methods declared in this class (not the  */
	/* inherited ones), in declaration order.              */
	/*******************************************************/
	public List<TypeClassVarDec> members = new ArrayList<TypeClassVarDec>();

	public TypeClass(TypeClass father, String name)
	{
		this.name = name;
		this.father = father;
	}

	@Override
	public boolean isClass() { return true; }

	public void addMember(String name, Type t)
	{
		members.add(new TypeClassVarDec(t, name));
	}

	/* A member declared in this class itself, or null */
	public TypeClassVarDec findOwnMember(String name)
	{
		for (TypeClassVarDec m : members)
		{
			if (m.name.equals(name)) return m;
		}
		return null;
	}

	/* A member of this class or of one of its superclasses, or null */
	public TypeClassVarDec findMember(String name)
	{
		for (TypeClass c = this; c != null; c = c.father)
		{
			TypeClassVarDec m = c.findOwnMember(name);
			if (m != null) return m;
		}
		return null;
	}

	/* True if this class is other, or (directly or indirectly) extends it */
	public boolean isSubclassOf(TypeClass other)
	{
		for (TypeClass c = this; c != null; c = c.father)
		{
			if (c == other) return true;
		}
		return false;
	}
}
