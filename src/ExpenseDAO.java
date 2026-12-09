import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseDAO {

    // Add a new expense
    public void addExpense(Expense expense) {

        String sql = "INSERT INTO expenses " +
                     "(amount, category, expense_date, description) " +
                     "VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, expense.getAmount());
            stmt.setString(2, expense.getCategory());
            stmt.setDate(3, Date.valueOf(expense.getExpenseDate()));
            stmt.setString(4, expense.getDescription());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get all expenses
    public List<Expense> getAllExpenses() {

        List<Expense> expenses = new ArrayList<>();

        String sql = "SELECT * FROM expenses ORDER BY expense_date DESC";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                int id = rs.getInt("id");
                double amount = rs.getDouble("amount");
                String category = rs.getString("category");
                LocalDate date = rs.getDate("expense_date").toLocalDate();
                String description = rs.getString("description");

                expenses.add(
                    new Expense(id, amount, category, date, description)
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return expenses;
    }

    // Delete an expense
    public void deleteExpense(int id) {

        String sql = "DELETE FROM expenses WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
        // Update an existing expense
    public void updateExpense(Expense expense) {

        String sql = "UPDATE expenses SET amount = ?, category = ?, " +
                     "expense_date = ?, description = ? WHERE id = ?";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setDouble(1, expense.getAmount());
            stmt.setString(2, expense.getCategory());
            stmt.setDate(3, Date.valueOf(expense.getExpenseDate()));
            stmt.setString(4, expense.getDescription());
            stmt.setInt(5, expense.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    public double getTotalByCategory(String category) {

    String sql =
            "SELECT SUM(amount) FROM expenses WHERE category = ?";

    try (Connection conn = Database.getConnection();
         PreparedStatement stmt =
                 conn.prepareStatement(sql)) {

        stmt.setString(1, category);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {

            return rs.getDouble(1);
        }

    } catch (SQLException e) {

        e.printStackTrace();
    }

    return 0;
}
}