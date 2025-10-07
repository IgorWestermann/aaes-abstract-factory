package org.example;

public class WithdrawFactory implements TransactionFactory {
    @Override
    public Transaction createTransaction(double amount) {
        return new WithdrawTransaction(amount);
    }
}
