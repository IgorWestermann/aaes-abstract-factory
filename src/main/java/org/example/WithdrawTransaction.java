package org.example;

public class WithdrawTransaction extends Transaction {
    public WithdrawTransaction(double amount) {
        super(amount);
    }

    @Override
    public void execute() {
        if (debit(this.amount)) {
            System.out.println("Realizando um saque de R$" + amount + ". Novo saldo: R$" + getAccountBalance());
        } else {
            System.out.println("ERRO: Saldo insuficiente para saque de R$" + amount);
        }
    }
}
