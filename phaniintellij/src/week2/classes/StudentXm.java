package week2.classes;
class Students{
    int id;
    String name;

    public Students(int id,String name) {
        this.id = id;
        this.name=name;
    }
    void display(){
        System.out.println(this.id);
        System.out.println(this.name);
    }
}
public class StudentXm {
    public static void main(String[] args) {
        Students obj=new Students(1,"venkat");
        obj.display();
    }
}
