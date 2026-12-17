package week4;
class Tiger{
    void eat(){
        System.out.println("tiger is eating");
    }
    void eat(String chicken){
        System.out.println(chicken);
    }
    void eat(int bisleri){
        System.out.println(bisleri);
    }
}
public class AnimalEx {
    public static void main(String[] args) {
        Tiger obj=new Tiger();
        obj.eat();
        obj.eat("potlam biryani");
        obj.eat(455456);
    }
}
