package org.example;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

public class TransferTransactionTest {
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
    @DisplayName("TransferTransaction executes successfully and updates balance")
    void transferTransaction_executesSuccessfully() {
        double transferAmount = 100.00;
        TransactionFactory factory = new TransferFactory();
        Transaction transfer = factory.createTransaction(transferAmount);

        transfer.execute();

        double expectedBalance = INITIAL_BALANCE - transferAmount;
        assertEquals(expectedBalance, Transaction.getAccountBalance(), 0.001, "Balance should be debited by transfer amount.");
    }
}