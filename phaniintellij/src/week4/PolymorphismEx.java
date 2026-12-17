package week4;

class Mat {
    int add(int a, int b) {
        return a + b;
    }

    int add(int a, int b, int c) {
        return a + b + c;
    }
}

public class PolymorphismEx {
    public static void main(String[] args) {
        Mat obj = new Mat();
        System.out.println(obj.add(1, 2, 8));
        System.out.println(obj.add(1, 2));
    }
}

/*
polymorphism - 2 types
compileTime Polymorphism(method overloading)
Runtime polymorphism(method overriding)
--===================================
COMPILE TIME POLYMORPHISM
--------------------
same class
method name should be same
return type should be same
no of parameters should be different

RUNTIME POLYMORPHISM
--------------------
multiple class
method name should be same
return type should be same
no of parameters should be same

*/