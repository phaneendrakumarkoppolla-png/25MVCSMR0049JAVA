package week3.arrays;

class Employee {
    int id;

    public Employee() {
        this(10);
    }

    public Employee(int id) {
        this.id = id;
    }
    void callAnotherMethod(){
        this.callinganother();
    }
    void callinganother(){
        System.out.println("calling method");
    }
    void act(Employee obj){
        System.out.println(this.id);
    }
    void callmethod(){
        act(this);
        
    }
}

public class ThisNotes {
    public static void main(String[] args) {
        Employee obj = new Employee();
        obj.callAnotherMethod();
    }
}
/*

In Java the this keyword refers to the current object.
Simply, this means the object that is currently executing the method or constructor.

No.	Usage	                 Meaning
1	this.variable	       Access current class variable
2	this.method()	       Call current class method
3	this()	               Call current class constructor
4	method(this)	        Pass current object to a method
5	new AnotherClass(this)	 Pass current object to another constructor
6	return this             	Return current object

Important Rules of this
1. this refers to the current object.
2. this cannot be used inside a static method.
3. this() must be the first statement in a constructor.
4. We cannot use both this() and super() as constructor calls in the same constructor.
5. this is not a keyword to create a new object.

*/