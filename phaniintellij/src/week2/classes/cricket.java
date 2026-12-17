package week2.classes;
class Domestic{
    int overs;
    void bowling(){
        System.out.println("starc is bowling");
        System.out.println(overs);
    }
}
public class cricket {
    public static void main(String[] args) {
     Domestic obj=new Domestic();
     obj.overs=30;
     obj.bowling();
    }
}
