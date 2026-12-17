package week4;
class Raju{
    int asset(){
        return 600000;
    }
}
class teja extends Raju{
    int asset(){
        return 800000;
    }
}
public class AssetEx {
    public static void main(String[] args) {
        teja obj=new teja();
        System.out.println(obj.asset());

        Raju obj1=new Raju();
        System.out.println(obj1.asset());
    }
}
