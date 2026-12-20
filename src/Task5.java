import java.util.Scanner;

class BankAccount {
    String accountNumber;
    int balance;

    void deposit(int amount) {
        balance = balance + amount;
    }

    void withdraw(int amount) {
        balance = balance - amount;
    }
}

public class Task5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount acc = new BankAccount();
        acc.accountNumber = "1";
        acc.balance = sc.nextInt();

        while (sc.hasNext()) {
            String cmd = sc.next();
            int amount = sc.nextInt();
            if (cmd.equals("deposit")) {
                acc.deposit(amount);
            } else if (cmd.equals("withdraw")) {
                acc.withdraw(amount);
            }
        }

        System.out.println(acc.balance);
    }
}