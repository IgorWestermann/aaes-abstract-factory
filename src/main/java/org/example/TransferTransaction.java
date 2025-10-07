package org.example;

public class TransferTransaction extends Transaction {
    public TransferTransaction(double amount) {
        super(amount);
    }

    @Override
    public void execute() {
        if (debit(this.amount)) {
            System.out.println("Realizando uma transferência de R$" + amount + ". Novo saldo: R$" + getAccountBalance());
        } else {
            System.out.println("ERRO: Saldo insuficiente para transferência de R$" + amount);
        }
    }
}
