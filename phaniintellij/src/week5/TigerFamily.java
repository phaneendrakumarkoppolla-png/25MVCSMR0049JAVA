package week5;
class Sherni{
    void eatingGame(){
        System.out.println("sherni won");
    }

}
class PuliBidda extends Sherni{
    void eatingGame(){
        System.out.println("pulibidda won");
    }
}
class PuliChinnaBidda extends PuliBidda{
    void eatingGame(){
        System.out.println("puliChinnabidda won");
    }
    void ludo(){
        System.out.println("puliChinnabidda ludo won");
    }
}
public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj=new PuliBidda();
        Sherni obj1=new PuliChinnaBidda();
        obj1.eatingGame();
    }
}
