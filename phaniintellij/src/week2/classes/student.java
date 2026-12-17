package week2.classes;

class Detail {
    int id=101;
    String name="teja";
    void study(){
        System.out.println("student is studying");
    }
    void display(){
        System.out.println("student id is" + id);
        System.out.println("student name is "+name);
    }
}
public class student {
    public static void main(String[] args) {
        Detail obj=new Detail();
        obj.study();
        obj.display();

    }
}
