package week6;
abstract class EdhoCinema{
    abstract void avatartechnology();
}
class Avatar extends EdhoCinema{

    @Override
    void avatartechnology() {
        System.out.println("i know avatar Technology");
    }
}
public class CinemaEx {
    public static void main(String[] args) {
        EdhoCinema obj=new Avatar();
        obj.avatartechnology();
    }
}
