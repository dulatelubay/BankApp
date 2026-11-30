package Classes;
import Additions.TransactionType;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private final TransactionType transactionType;
    private final LocalDateTime transactionDate;
    private final double transactionAmount;
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    public Transaction(TransactionType transactionType, double transactionAmount) {
        this.transactionType = transactionType;
        this.transactionDate = LocalDateTime.now();
        this.transactionAmount = transactionAmount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }
    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }
    public double getTransactionAmount() {
        return transactionAmount;
    }

    @Override
    public String toString() {
        return "Transaction: " + transactionDate.format(FORMAT) + " | " + transactionType + " | " + transactionAmount;
    }
}
