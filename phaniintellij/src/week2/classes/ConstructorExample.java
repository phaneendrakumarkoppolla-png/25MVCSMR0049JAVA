package week2.classes;

class Baby {
    String name;

    public Baby(String name) {
        this.name = name;
        System.out.println(this.name);
    }

    void display() {
        System.out.println(this.name);
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Baby obj = new Baby("teja");
    }
}

//constructor
// it is a special type of method(not a method)
//no return type
//name should be same as class name
// it is used to initialize an object
//it is called when an object is created