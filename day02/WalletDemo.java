package day02;

class InsufficientBalanceException extends Exception {
    private static final long serialVersionUID = 1L;

    InsufficientBalanceException(int shortfall) {
        super("Payment declined. Add Rs " + shortfall + " to continue.");
    }
}

class Wallet {
    private int balance;

    Wallet(int openingBalance) {
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        balance = openingBalance;
    }

    void pay(int amount) throws InsufficientBalanceException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException(amount - balance);
        }
        balance -= amount;
    }

    int getBalance() {
        return balance;
    }
}

public class WalletDemo {
    public static void main(String[] args) {
        Wallet wallet = new Wallet(500);
        for (int amount : new int[] {120, 400, -10, 380}) {
            try {
                wallet.pay(amount);
                System.out.println("Paid Rs " + amount);
            } catch (InsufficientBalanceException | IllegalArgumentException error) {
                System.out.println(error.getMessage());
            }
            System.out.println("Balance: Rs " + wallet.getBalance());
        }
    }
}
