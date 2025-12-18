package Person_Inheritance;

public class SavingAccount extends Account {
    public SavingAccount(String accountNumber, double balance) {
        super(accountNumber, balance);
    }

 
    @Override
    public void withdraw(double balance) {
        if (getBalance() - balance >= 500) {
            super.withdraw(balance);
        } else {
            System.out.println("show low 500");
        }
    }

    public static void main(String[] args) {
        SavingAccount Acc = new SavingAccount("995-2-11621-2", 500);
        
        System.out.println("accountNumber : " + Acc.accountNumber());

        System.out.println("amount : " + Acc.getBalance());

     Acc.deposit(2000); 
        System.out.println("deposit : " + Acc.getBalance());
       
       Acc.withdraw(800);
      System.out.println("Balance Total : " + Acc.getBalance());

    }
}