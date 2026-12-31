package LabPrograms.abstractemployee05;

abstract class Employee{
    abstract void display();
}
interface Payable{
    void salary();
}
class Manager extends Employee implements Payable{

    @Override
    void display() {
        System.out.println("Manager Employee");
    }

    @Override
    public void salary() {
        System.out.println("Salary : 50000");
    }
}
class Developer extends Employee implements Payable{

    @Override
    void display() {
        System.out.println("Developer Employee");
    }

    @Override
    public void salary() {
        System.out.println("Salary : 50000");
    }
}

public class Main {
    public static void main(String[] args) {
        Payable p;
        p=new Manager();
        p.salary();

        p=new Developer();
        p.salary();
    }
}
