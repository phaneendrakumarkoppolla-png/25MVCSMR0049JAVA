package week2.classes;
class Student1{
    int id;
    String name;
    int age;

    public Student1(int k, String n) {
        id = k;
        name = n;
    }

    public Student1(int d, String n, int a) {
        id = d;
        name = n;
        age = a;
    }
    void display(){
        System.out.println(id+" "+name+" "+age);
    }
}
public class ConstructorOverloading {
    public static void main(String[] args) {
        Student1 s1=new Student1(23,"teja");
        Student1 s3=new Student1(34,"venkat",20);
        s1.display();
        s3.display();
    }
}
