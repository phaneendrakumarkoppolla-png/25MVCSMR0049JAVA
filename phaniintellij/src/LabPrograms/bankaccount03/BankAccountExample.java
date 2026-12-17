package LabPrograms.bankaccount03;

class BankAccount {
    private double balance;

    //setter method
    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Negative balance not allowed");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class BankAccountExample {
    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();

        // setting valid balance
        b1.setBalance(10000);
        System.out.println("Balance : " + b1.getBalance());

        // trying to set  egative balance
        b1.setBalance(-5000);
        System.out.println("Balance : " + b1.getBalance());

        // direct access is allowed
        //b1.balance = -5000 // compilation error


    }
}
