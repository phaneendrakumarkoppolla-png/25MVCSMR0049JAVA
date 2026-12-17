package week5;
class TejaDad{
    void laddu(){
        System.out.println("TejaDad won");
    }
}
class Teja extends TejaDad{
    void laddu(){
        System.out.println("Teja won");
    }
    void chain(){
        System.out.println("gold chain");
    }
}
public class RuntimePolymorphismEx {
    public static void main(String[] args) {
    TejaDad obj1=new TejaDad();
    Teja obj2=new Teja();
    TejaDad obj=new Teja();
    obj2.chain();
    }
}
/*
TejaDad obj=new Teja();
refernce         actual object
 */