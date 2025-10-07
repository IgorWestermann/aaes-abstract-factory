package org.example;

public interface TransactionFactory {
    Transaction createTransaction(double amount);
}
