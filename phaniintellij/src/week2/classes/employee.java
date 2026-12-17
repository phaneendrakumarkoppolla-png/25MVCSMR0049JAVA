package week2.classes;
class EmployeeDetail{
    int id=43;
    String name="venkat";
    float salary=50000;
    void display(){
        System.out.println("employee details:");
        System.out.println("id: "+id);
        System.out.println("name: "+name);
        System.out.println("salary: "+salary);
    }
}

public class employee {
    public static void main(String[] args) {
        EmployeeDetail obj=new EmployeeDetail();
        obj.display();
    }
}
