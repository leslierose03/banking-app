public class SavingsAccount extends Account {
    private double interestRate = 0.02;

    public SavingsAccount(String accountNumber, double initialBalance) {
        super(accountNumber, initialBalance);
    }

    public void addInterest() {
        double interest = balance * interestRate;
        deposit(interest);
        System.out.println("Interest added: $" + interest);
    }

    @Override
    public void displayAccountType() {
        System.out.println("Account Type: Savings");
    }
}

