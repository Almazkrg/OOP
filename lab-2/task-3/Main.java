public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();

        SavingsAccount s1 = new SavingsAccount(1001, 5.0);
        SavingsAccount s2 = new SavingsAccount(1002, 3.5);
        CheckingAccount c1 = new CheckingAccount(2001);
        CheckingAccount c2 = new CheckingAccount(2002);

        bank.openAccount(s1);
        bank.openAccount(s2);
        bank.openAccount(c1);
        bank.openAccount(c2);

        s1.deposit(1000);
        s2.deposit(2000);

        c1.deposit(500);
        c1.withdraw(50);
        c1.deposit(100);
        c1.withdraw(30);
        c1.deposit(20);

        c2.deposit(300);
        c2.withdraw(100);

        System.out.println("Before bank update:");
        bank.printAccounts();

        bank.update();

        System.out.println("\nAfter bank update:");
        bank.printAccounts();

        bank.closeAccount(1002);

        System.out.println("\nAfter closing account 1002:");
        bank.printAccounts();
    }
}