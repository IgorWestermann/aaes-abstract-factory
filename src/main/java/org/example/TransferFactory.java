package org.example;

public class TransferFactory implements TransactionFactory {
    @Override
    public Transaction createTransaction(double amount) {
        return new TransferTransaction(amount);
    }
}
