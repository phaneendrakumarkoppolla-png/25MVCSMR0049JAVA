package week6;
abstract class VijayShankar{
    abstract void helicoptershpt();

    void drive(){
        System.out.println("i know cover drive");
    }
}
class MS extends VijayShankar{

    @Override
    void helicoptershpt() {
        System.out.println("i know helicopter shot");
    }
}
public class CricketEx {
    public static void main(String[] args) {
        VijayShankar obj=new MS();
        obj.helicoptershpt();
        obj.drive();
    }
}
