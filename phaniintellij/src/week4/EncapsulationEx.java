package week4;
class Student{
    int sid;
    String sname;

    public int getSid() {
        return sid;
    }

    public void setSid(int sid) {
        if (sid>0){
            this.sid = sid;
        }

    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }
}
public class EncapsulationEx {
    public static void main(String[] args) {
        Student s1=new Student();
        s1.setSid(854);
        System.out.println(s1.sid);
    }
}
/*
* Encapsulation

Binding data & methods together in an single entity
(to protect data through methods)

keep variables private,
access variable through (which are public)
 */