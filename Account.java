class BankAccount {
    String accountHolder;
    double balance;

    // Constructor
    public BankAccount(String accountHolder, double initialBalance) {
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    // Method using if-else for logic
    public boolean processTransaction(String type, double amount) {
        if (type.equalsIgnoreCase("deposit")) {
            balance += amount;
            return true;
        } else if (type.equalsIgnoreCase("withdraw")) {
            if (balance >= amount) {
                balance -= amount;
                return true;
            } else {
                return false; // Insufficient funds
            }
        } else {
            return false; // Unknown transaction type
        }
    }
}

public class Account {
    public static void main(String[] args) {
        BankAccount myAccount = new BankAccount("John Doe", 500.0);

        boolean t1 = myAccount.processTransaction("deposit", 200.0);
        System.out.println("Deposit successful? " + t1 + ". New Balance: " + myAccount.balance);
        // Output: true, 700.0

        boolean t2 = myAccount.processTransaction("withdraw", 1000.0);
        System.out.println("Withdrawal successful? " + t2 + ". Balance: " + myAccount.balance);
        // Output: false, 700.0
    }
}

