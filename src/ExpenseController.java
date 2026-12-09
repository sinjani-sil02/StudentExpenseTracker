import java.time.LocalDate;
import java.util.List;

public class ExpenseController {

    private ExpenseDAO expenseDAO;

    public ExpenseController() {
        expenseDAO = new ExpenseDAO();
    }

    // Add expense
    public void addExpense(double amount, String category,
                           LocalDate date, String description) {

        Expense expense = new Expense(
                amount,
                category,
                date,
                description
        );

        expenseDAO.addExpense(expense);
    }

    // Get all expenses
    public List<Expense> getAllExpenses() {
        return expenseDAO.getAllExpenses();
    }

    // Delete expense
    public void deleteExpense(int id) {
        expenseDAO.deleteExpense(id);
    }
    // Update expense
public void updateExpense(int id, double amount, String category,
                          LocalDate date, String description) {

    Expense expense = new Expense(
            id,
            amount,
            category,
            date,
            description
    );

    expenseDAO.updateExpense(expense);
    }
    public double getTotalByCategory(String category) {
    return expenseDAO.getTotalByCategory(category);
}
}