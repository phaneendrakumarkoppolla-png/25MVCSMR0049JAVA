package week4;
class Mom{
    int height(){
        return 5;
    }
}
class sister extends Mom{

}
class brother extends Mom{
    int height(){
        return 6;
    }
}
public class HeirarEx {
    public static void main(String[] args) {
        sister obj=new sister();
        System.out.println(obj.height());
        brother obj1=new brother();
        System.out.println(obj1.height());
        Mom obj2=new Mom();
        System.out.println(obj2.height());
    }
}
