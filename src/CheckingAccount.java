public class CheckingAccount extends Account {
    private double overdraftLimit = 500;

    public CheckingAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance + overdraftLimit) {
            balance -= amount;
            System.out.println("Withdrawn (Checking): $" + amount);
        } else {
            System.out.println("Withdrawal exceeds overdraft limit!");
        }
    }

    @Override
    public void displayAccountType() {
        System.out.println("Account Type: Checking");
    }
}

