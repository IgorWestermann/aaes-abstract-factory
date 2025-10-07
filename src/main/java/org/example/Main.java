package org.example;



public class Main {
    public static void main(String[] args) {

        Transaction.resetBalance(1000.00);
        System.out.println("--- Initial Account Balance: R$" + Transaction.getAccountBalance() + " ---");
        System.out.println("\n--- Processing Transactions ---\n");

        TransactionFactory depositFactory = new DepositFactory();
        TransactionFactory withdrawFactory = new WithdrawFactory();
        TransactionFactory transferFactory = new TransferFactory();

        double depositAmount = 500.00;
        System.out.println("Request: Deposit R$" + depositAmount);
        Transaction depositTransaction = depositFactory.createTransaction(depositAmount);
        depositTransaction.execute();
        System.out.println("Current Balance: R$" + Transaction.getAccountBalance() + "\n");


        double withdrawAmount = 250.75;
        System.out.println("Request: Withdraw R$" + withdrawAmount);
        Transaction withdrawTransaction = withdrawFactory.createTransaction(withdrawAmount);
        withdrawTransaction.execute();
        System.out.println("Current Balance: R$" + Transaction.getAccountBalance() + "\n");


        double transferAmount = 100.00;
        System.out.println("Request: Transfer R$" + transferAmount);
        Transaction transferTransaction = transferFactory.createTransaction(transferAmount);
        transferTransaction.execute();
        System.out.println("Current Balance: R$" + Transaction.getAccountBalance() + "\n");


        double largeWithdrawAmount = 900.00;
        System.out.println("Request: Withdraw R$" + largeWithdrawAmount + " (Expecting failure)");
        Transaction failedWithdrawal = withdrawFactory.createTransaction(largeWithdrawAmount);
        failedWithdrawal.execute();
        System.out.println("Current Balance: R$" + Transaction.getAccountBalance() + "\n");
        System.out.println("--- Final Account Balance: R$" + Transaction.getAccountBalance() + " ---");
    }
}