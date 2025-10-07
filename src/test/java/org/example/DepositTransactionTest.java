package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class DepositTransactionTest {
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
    @DisplayName("DepositTransaction executes, updates balance, and prints correct message")
    void depositTransaction_executesCorrectly() {
        double depositAmount = 200.50;
        TransactionFactory factory = new DepositFactory();
        Transaction deposit = factory.createTransaction(depositAmount);

        deposit.execute();

        double expectedBalance = INITIAL_BALANCE + depositAmount;
        assertEquals(expectedBalance, Transaction.getAccountBalance(), 0.001, "Balance should be credited.");

        String expectedOutput = "Realizando um depósito de R$" + depositAmount + ". Novo saldo: R$" + expectedBalance;
        assertEquals(expectedOutput, outputStreamCaptor.toString().trim(), "Deposit message is incorrect.");
    }
}