package Person_Inheritance;

public class Account {
    private String accountNumber;
    private double balance;

    public Account(String accountNumber, double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }
    
    public void accountNumber (String accountNumber){
     this.accountNumber = accountNumber;
}
    
    public  String accountNumber (){
        return accountNumber;
        
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance = balance+amount;
            System.out.println("deposit In : " + amount);
        }
    }
    
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance = balance-amount;
            System.out.println("withdraw Out : " + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }
    
    public double getBalance() {
        return balance;
    }
}