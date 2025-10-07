package org.example;

public class DepositTransaction extends Transaction {
    public DepositTransaction(double amount) {
        super(amount);
    }

    @Override
    public void execute() {
        credit(this.amount);
        System.out.println("Realizando um depósito de R$" + amount + ". Novo saldo: R$" + getAccountBalance());
    }
}
