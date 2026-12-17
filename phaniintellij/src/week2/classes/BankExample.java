package week2.classes;
class Bank{
    int amount;
    void deposit(int a){
        this.amount+=a;
    }
    void withdraw(int b){
        if (this.amount>0){
            this.amount-=b;
        }else{
            System.out.println("invalid");
        }
    }
    void CheckBalance(){
        System.out.println(amount);
    }
}
public class BankExample {
    public static void main(String[] args) {
        Bank obj=new Bank();
        obj.deposit(200);
        obj.deposit(500);
        obj.deposit(9685384);
        obj.withdraw(-1);
        obj.CheckBalance();
    }
}
