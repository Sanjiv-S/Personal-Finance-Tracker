package financeapp.web;

import financeapp.core.Category;
import financeapp.core.FinanceManager;
import financeapp.core.Transaction;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class FinanceController {

    private final FinanceManager manager = new FinanceManager();

    // Simple overall monthly budget (you can change this value)
    private static final double MONTHLY_BUDGET = 20000.0;

    @GetMapping("/transactions")
    public List<Transaction> getAll() {
        return manager.getAll();
    }

    @GetMapping("/recurring")
    public List<Transaction> getRecurring() {
        return manager.getRecurringTransactions();
    }

    @PostMapping("/transactions")
    public String add(@RequestBody TransactionRequest req) {
        double amount = req.isIncome() ? Math.abs(req.getAmount()) : -Math.abs(req.getAmount());
        Category category = Category.valueOf(req.getCategory().toUpperCase());

        manager.add(
                LocalDate.now(),
                req.getDescription(),
                amount,
                category,
                req.isRecurring(),
                req.getRecurrenceType()
        );
        return "OK";
    }

    @GetMapping("/summary")
    public Summary getSummary() {
        double totalIncome = manager.getIncome();
        double totalExpense = manager.getExpense();
        double balance = manager.getBalance();

        double monthExpense = manager.getExpenseForCurrentMonth();
        double weekExpense = manager.getExpenseForCurrentWeek();
        Map<Category, Double> categoryTotals = manager.getCategoryTotalsForCurrentMonth();

        List<String> alerts = new ArrayList<>();

        // Budget Alerts
        if (Math.abs(monthExpense) > MONTHLY_BUDGET) {
            alerts.add("Monthly budget exceeded! Spent: " + Math.abs(monthExpense));
        } else if (Math.abs(monthExpense) > MONTHLY_BUDGET * 0.8) {
            alerts.add("Warning: You have used more than 80% of your monthly budget.");
        }

        return new Summary(
                totalIncome,
                totalExpense,
                balance,
                monthExpense,
                weekExpense,
                categoryTotals,
                alerts
        );
    }

    // ===== DTOs =====

    public static class TransactionRequest {
        private String description;
        private double amount;
        private String category;
        private boolean income;
        private boolean recurring;
        private String recurrenceType; // "NONE", "MONTHLY", "WEEKLY"

        public TransactionRequest() {}

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }

        public double getAmount() { return amount; }
        public void setAmount(double amount) { this.amount = amount; }

        public String getCategory() { return category; }
        public void setCategory(String category) { this.category = category; }

        public boolean isIncome() { return income; }
        public void setIncome(boolean income) { this.income = income; }

        public boolean isRecurring() { return recurring; }
        public void setRecurring(boolean recurring) { this.recurring = recurring; }

        public String getRecurrenceType() { return recurrenceType; }
        public void setRecurrenceType(String recurrenceType) { this.recurrenceType = recurrenceType; }
    }

    public static class Summary {
        private double totalIncome;
        private double totalExpense;
        private double balance;
        private double monthExpense;
        private double weekExpense;
        private Map<Category, Double> categoryTotals;
        private List<String> alerts;

        public Summary(double totalIncome,
                       double totalExpense,
                       double balance,
                       double monthExpense,
                       double weekExpense,
                       Map<Category, Double> categoryTotals,
                       List<String> alerts) {
            this.totalIncome = totalIncome;
            this.totalExpense = totalExpense;
            this.balance = balance;
            this.monthExpense = monthExpense;
            this.weekExpense = weekExpense;
            this.categoryTotals = categoryTotals;
            this.alerts = alerts;
        }

        public double getTotalIncome() { return totalIncome; }
        public double getTotalExpense() { return totalExpense; }
        public double getBalance() { return balance; }
        public double getMonthExpense() { return monthExpense; }
        public double getWeekExpense() { return weekExpense; }
        public Map<Category, Double> getCategoryTotals() { return categoryTotals; }
        public List<String> getAlerts() { return alerts; }
    }
}
