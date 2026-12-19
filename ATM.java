import java.util.Scanner;

class Account {
    private String user;
    private int pin;
    private double balance;
    private String type;

    Account(String user, int pin, double balance, String type) {
        this.user = user;
        this.pin = pin;
        this.balance = balance;
        this.type = type;
    }

    boolean checkPin(int enteredPin) { return pin == enteredPin; }
    double getBalance()              { return balance; }
    String getUser()                 { return user; }
    String getType()                 { return type; }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        return true;
    }
}

class Messages {
    // index 0 = English, 1 = Hindi, 2 = Gujarati
    static final String[] WELCOME  = {"Welcome", "Swagat hai", "Swagat che"};
    static final String[] ENTER_PIN = {"Enter PIN: ", "PIN daalein: ", "PIN nakho: "};
    static final String[] MENU     = {
        "1. Withdrawal\n2. Check Balance\n3. Exit",
        "1. Paise nikalein\n2. Balance dekhein\n3. Bahar jaayein",
        "1. Paisa upado\n2. Balance juo\n3. Bahar nikdo"
    };
}

public class ATM {
    static Scanner in = new Scanner(System.in);

    static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(in.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a number: ");
            }
        }
    }

    public static void main(String[] args) {
        Account[] accounts = {
            new Account("dhruv", 123456, 50000, "Saving"),
            new Account("Abhishek", 149790, 80000, "Current")
        };

        System.out.println("Select Language: 1. English  2. Hindi  3. Gujarati");
        int lang = readInt() - 1;
        if (lang < 0 || lang > 2) lang = 0;

        System.out.println(Messages.WELCOME[lang]);
        System.out.print("Username: ");
        String name = in.nextLine().trim();
        System.out.print(Messages.ENTER_PIN[lang]);
        int pin = readInt();

        Account acc = null;
        for (Account a : accounts) {
            if (a.getUser().equalsIgnoreCase(name) && a.checkPin(pin)) {
                acc = a;
                break;
            }
        }
        if (acc == null) {
            System.out.println("Invalid user or PIN.");
            return;
        }

        boolean running = true;
        while (running) {
            System.out.println("\n" + acc.getType() + " account");
            System.out.println(Messages.MENU[lang]);
            switch (readInt()) {
                case 1:
                    System.out.print("Amount: ");
                    double amt = readInt();
                    System.out.println(acc.withdraw(amt) ? "Done. Please collect cash." : "Invalid amount or insufficient balance.");
                    break;
                case 2:
                    System.out.println("Balance: " + acc.getBalance());
                    break;
                case 3:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}