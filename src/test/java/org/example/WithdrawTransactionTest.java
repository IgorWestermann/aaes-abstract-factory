package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class WithdrawTransactionTest {
    private final PrintStream standardOut = System.out;
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final double INITIAL_BALANCE = 1000.00;

    @BeforeEach
    public void setUp() {
        Transaction.resetBalance(INITIAL_BALANCE);
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(standardOut);
    }

    @Test
    @DisplayName("WithdrawTransaction executes successfully, updates balance, and prints correct message")
    void withdrawTransaction_executesSuccessfully() {
        double withdrawAmount = 150.00;
        TransactionFactory factory = new WithdrawFactory();
        Transaction withdrawal = factory.createTransaction(withdrawAmount);

        withdrawal.execute();

        double expectedBalance = INITIAL_BALANCE - withdrawAmount;
        assertEquals(expectedBalance, Transaction.getAccountBalance(), 0.001, "Balance should be debited.");

        String expectedOutput = "Realizando um saque de R$" + withdrawAmount + ". Novo saldo: R$" + expectedBalance;
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim(), "Successful withdrawal message is incorrect.");
    }

    @Test
    @DisplayName("WithdrawTransaction fails on insufficient funds and prints error message")
    void withdrawTransaction_failsOnInsufficientFunds() {
        double largeAmount = 2000.00;
        TransactionFactory factory = new WithdrawFactory();
        Transaction withdrawal = factory.createTransaction(largeAmount);

        withdrawal.execute();

        assertEquals(INITIAL_BALANCE, Transaction.getAccountBalance(), 0.001, "Balance should not change on failure.");

        String expectedOutput = "ERRO: Saldo insuficiente para saque de R$" + largeAmount;
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim(), "Failure withdrawal message is incorrect.");
    }
}