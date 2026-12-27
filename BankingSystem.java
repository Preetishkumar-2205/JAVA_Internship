import java.util.*;

interface Transactable {
    void deposit(double amount);
    void withdraw(double amount);
}

abstract class Account implements Transactable {
    private final String holder;                
    private double balance;
    private final List<String> history = new ArrayList<>();

    Account(String holder) { this.holder = holder; }

    public String getHolder() { return holder; }
    public double getBalance() { return balance; }
    public List<String> getHistory() { return Collections.unmodifiableList(history); }

    protected abstract double minimumBalance();  

    @Override
    public void deposit(double amount) {
        check(amount);
        balance += amount;
        history.add("Deposit: " + amount + " | Balance: " + balance);
    }

    @Override
    public void withdraw(double amount) {
        check(amount);
        if (balance - amount < minimumBalance()) {
            throw new IllegalArgumentException("Insufficient balance");
        }
        balance -= amount;
        history.add("Withdraw: " + amount + " | Balance: " + balance);
    }

    private void check(double amount) {
        if (!(amount > 0) || Double.isInfinite(amount)) {
            throw new IllegalArgumentException("Enter a valid positive amount");
        }
    }
}

class SavingsAccount extends Account {
    SavingsAccount(String holder) { super(holder); }
    @Override protected double minimumBalance() { return 500; }
}

class CurrentAccount extends Account {
    CurrentAccount(String holder) { super(holder); }
    @Override protected double minimumBalance() { return 0; }
}

public class BankingSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = "";
        while (!name.matches("[A-Za-z]+( [A-Za-z]+)*")) {
            System.out.print("Account holder name: ");
            name = sc.nextLine().trim();
            if (!name.matches("[A-Za-z]+( [A-Za-z]+)*")) {
                System.out.println("Name must contain letters and spaces only");
            }
        }

        Account acc = null;
        while (acc == null) {
            System.out.print("Type (1.Savings 2.Current): ");
            String type = sc.nextLine().trim().toLowerCase();
            if (type.equals("1") || type.equals("savings")) {
                acc = new SavingsAccount(name);          // polymorphism
            } else if (type.equals("2") || type.equals("current")) {
                acc = new CurrentAccount(name);
            } else {
                System.out.println("Enter 1 or 2");
            }
        }
        System.out.println(acc.getClass().getSimpleName() + " created for " + acc.getHolder());

        while (true) {
            System.out.println("\n1.Deposit 2.Withdraw 3.Balance 4.History 5.Exit");
            String choice = sc.nextLine().trim();
            if (choice.equals("5")) break;
            try {
                switch (choice) {
                    case "1":
                    case "2":
                        System.out.print("Amount: ");
                        double amt = Double.parseDouble(sc.nextLine());
                        if (choice.equals("1")) acc.deposit(amt);
                        else acc.withdraw(amt);
                        System.out.println("Done");
                        break;
                    case "3":
                        System.out.println(acc.getHolder() + ": " + acc.getBalance());
                        break;
                    case "4":
                        acc.getHistory().forEach(System.out::println);
                        break;
                    default:
                        System.out.println("Invalid choice");
                }
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
        sc.close();
    }
}