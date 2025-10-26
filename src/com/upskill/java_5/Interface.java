package com.upskill.java_5;

//interface will only have abstract methods


	/*(Parent)          (Keyword)    (Child)          (Keyword)    (GrandChild)
	 * Class            extends       Class
	 * Abstract Class   extends       Class
	 * Interface        implements    Class
	 * Interface(2)     extends       Interface (3+2)  implements   Class (-5)
	 * Interface        Implements    Abstract Class
	 * Abstract Class   extends       Interface(2+2)   implements   Class (-4)      */
	 
public interface Interface {

public abstract void icar ();
	
	public abstract void icolor();
	
	public abstract int isear();
	
	public abstract int iwheel();
	
	public abstract int idoor();
	
	
	
}
