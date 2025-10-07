package org.example;

public class DepositFactory implements TransactionFactory {
    @Override
    public Transaction createTransaction(double amount) {
        return new DepositTransaction(amount);
    }
}
