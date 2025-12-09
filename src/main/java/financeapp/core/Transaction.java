package financeapp.core;

import java.time.LocalDate;

public class Transaction {

    private int id;
    private LocalDate date;
    private String description;
    private double amount;
    private Category category;

    // NEW FIELDS
    private boolean recurring;      // true if rent, subscription, etc.
    private String recurrenceType;  // "NONE", "MONTHLY", "WEEKLY"

    public Transaction(int id,
                       LocalDate date,
                       String description,
                       double amount,
                       Category category,
                       boolean recurring,
                       String recurrenceType) {
        this.id = id;
        this.date = date;
        this.description = description;
        this.amount = amount;
        this.category = category;
        this.recurring = recurring;
        this.recurrenceType = recurrenceType;
    }

    // Getters (needed for JSON)
    public int getId() {
        return id;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isRecurring() {
        return recurring;
    }

    public String getRecurrenceType() {
        return recurrenceType;
    }
}
