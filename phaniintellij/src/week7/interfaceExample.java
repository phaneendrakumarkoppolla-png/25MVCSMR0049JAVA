package week7;

interface Flyable{
    void fly();
}

class Robo implements Flyable{

    @Override
    public void fly() {
        System.out.println("Robo can fly");
    }
}

class PakshiRaja implements Flyable{

    @Override
    public void fly() {
        System.out.println("Pakshi Raja can fly");
    }
}
public class interfaceExample {
    public static void main(String[] args) {
        Flyable obj1=new Robo();
        Flyable obj2=new PakshiRaja();

        obj1.fly();
        obj2.fly();
    }
}
