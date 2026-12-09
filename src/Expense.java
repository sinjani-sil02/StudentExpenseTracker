import java.time.LocalDate;

public class Expense {

    private int id;
    private double amount;
    private String category;
    private LocalDate expenseDate;
    private String description;

    public Expense(int id, double amount, String category,
                   LocalDate expenseDate, String description) {
        this.id = id;
        this.amount = amount;
        this.category = category;
        this.expenseDate = expenseDate;
        this.description = description;
    }

    public Expense(double amount, String category,
                   LocalDate expenseDate, String description) {
        this(0, amount, category, expenseDate, description);
    }

    public int getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }

    public String getCategory() {
        return category;
    }

    public LocalDate getExpenseDate() {
        return expenseDate;
    }

    public String getDescription() {
        return description;
    }
}