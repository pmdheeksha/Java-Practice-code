public class BankAccount {
    int accountNumber;
    String accountHolder;
    int balance;
    BankAccount(int baccountNumber,String baccountHolder,int bbalance){
        accountNumber=baccountNumber;
        accountHolder=baccountHolder;
        balance=bbalance;
    }
      void deposit(int amount) {
        balance = balance + amount;
    }
      void withdraw(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
        }
    }

        void displayBalance(String label) {
        System.out.println(label + balance);
    }
        public static void main(String[] args){
        BankAccount b = new BankAccount(2345,"Dheeksha",5000);
        b.displayBalance("Initial value: ");

        b.deposit(2000);
        b.displayBalance("After Deposit: ");

        b.withdraw(3000);
        b.displayBalance("After withdrawal: ");

        b.displayBalance("Final Balance: ");
    }
}

