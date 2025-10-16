public class Main {
    public static void main(String[] args) {
        Account acc1 = new SavingsAccount("SA1001", 1000);
        Account acc2 = new CheckingAccount("CA2001", 500);

        acc1.deposit(200);
        acc1.withdraw(100);
        ((SavingsAccount) acc1).addInterest();
        acc1.displayAccountType();

        acc2.withdraw(800);
        acc2.displayAccountType();

        System.out.println("Balance of " + acc1.getAccountNumber() + ": $" + acc1.getBalance());
        System.out.println("Balance of " + acc2.getAccountNumber() + ": $" + acc2.getBalance());
    }
}