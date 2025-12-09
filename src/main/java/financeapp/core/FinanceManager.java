package financeapp.core;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class FinanceManager {

    private final List<Transaction> transactions = new ArrayList<>();
    private int nextId = 1;

    public List<Transaction> getAll() {
        return transactions;
    }

    public void add(LocalDate date,
                    String description,
                    double amount,
                    Category category,
                    boolean recurring,
                    String recurrenceType) {

        transactions.add(new Transaction(
                nextId++,
                date,
                description,
                amount,
                category,
                recurring,
                recurrenceType == null ? "NONE" : recurrenceType
        ));
    }

    public double getIncome() {
        return transactions.stream()
                .filter(t -> t.getAmount() > 0)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getExpense() {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getBalance() {
        return getIncome() + getExpense();
    }

    // ===== NEW: Monthly / Weekly / Category reports =====

    public double getExpenseForMonth(YearMonth ym) {
        return transactions.stream()
                .filter(t -> t.getAmount() < 0)
                .filter(t -> YearMonth.from(t.getDate()).equals(ym))
                .mapToDouble(Transaction::getAmount)
                .sum();
    }

    public double getExpenseForCurrentMonth() {
        return getExpenseForMonth(YearMonth.now());
    }

    public double getExpenseForCurrentWeek() {
    LocalDate today = LocalDate.now();
    LocalDate startOfWeek = today;

    // Define week as Monday–Sunday
    while (startOfWeek.getDayOfWeek() != DayOfWeek.MONDAY) {
        startOfWeek = startOfWeek.minusDays(1);
    }
    LocalDate endOfWeek = startOfWeek.plusDays(6);

    double sum = 0.0;
    for (Transaction t : transactions) {
        if (t.getAmount() < 0) {
            LocalDate d = t.getDate();
            if (!d.isBefore(startOfWeek) && !d.isAfter(endOfWeek)) {
                sum += t.getAmount();
            }
        }
    }
    return sum;
}

    public Map<Category, Double> getCategoryTotalsForCurrentMonth() {
    YearMonth current = YearMonth.now();
    Map<Category, Double> map = new EnumMap<>(Category.class);

    // initialize all categories to 0
    for (Category c : Category.values()) {
        map.put(c, 0.0);
    }

    for (Transaction t : transactions) {
        // Only this month AND only expenses (amount < 0)
        if (YearMonth.from(t.getDate()).equals(current) && t.getAmount() < 0) {
            Category c = t.getCategory();
            double old = map.get(c);
            // Use absolute value so chart shows positive slices
            map.put(c, old + Math.abs(t.getAmount()));
        }
    }
    return map;
}


    public List<Transaction> getRecurringTransactions() {
        List<Transaction> list = new ArrayList<>();
        for (Transaction t : transactions) {
            if (t.isRecurring()) {
                list.add(t);
            }
        }
        return list;
    }
}
