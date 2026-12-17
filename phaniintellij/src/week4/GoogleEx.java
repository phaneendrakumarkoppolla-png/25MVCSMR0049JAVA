package week4;
class GoogleAccount{
    int id;
    String password;

    public int getId() {
        return id;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public GoogleAccount(int id, String password) {
        this.id = id;
        this.password = password;
    }
}
public class GoogleEx {
    public static void main(String[] args) {
        GoogleAccount obj=new GoogleAccount(129,"teja98633");
        System.out.println(obj.password);
        obj.setPassword("venky34523");
        System.out.println(obj.password);

    }
}