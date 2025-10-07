package org.example;

public abstract class Transaction {
    private static double accountBalance = 1000.00;
    protected double amount;

    public Transaction(double amount) {
        this.amount = amount;
    }

    public abstract void execute();

    public static void resetBalance(double initialAmount) {
        accountBalance = initialAmount;
    }

    public static double getAccountBalance() {
        return accountBalance;
    }

    protected static void credit(double amount) {
        accountBalance += amount;
    }

    protected static boolean debit(double amount) {
        if (accountBalance >= amount) {
            accountBalance -= amount;
            return true;
        }
        return false;
    }
}
