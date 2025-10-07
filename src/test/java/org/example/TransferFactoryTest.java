package org.example;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class TransferFactoryTest {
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
    @DisplayName("TransferFactory should create a TransferTransaction")
    void transferFactory_createsTransferTransaction() {
        TransactionFactory factory = new TransferFactory();
        Transaction transaction = factory.createTransaction(10.0);
        assertTrue(transaction instanceof TransferTransaction);
    }
}