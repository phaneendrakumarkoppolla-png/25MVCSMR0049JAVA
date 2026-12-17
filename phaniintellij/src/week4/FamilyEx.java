package week4;
class GrandMother{
    void chubby(){
        System.out.println("so cute");
    }
}
class Mother extends GrandMother{

}
class child extends Mother{
    void engineer(){
        System.out.println("i am engineer");
    }
}
public class FamilyEx {
    public static void main(String[] args) {
//        child obj=new child();
//        obj.chubby();
//        obj.engineer();
        GrandMother obj=new GrandMother();
        obj.chubby();
    }
}
