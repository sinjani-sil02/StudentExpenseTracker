import javafx.application.Application;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class App extends Application {

    private ExpenseController controller;

    private TableView<Expense> table;
    private ObservableList<Expense> expenseList;

    private TextField amountField;
    private ComboBox<String> categoryBox;
    private DatePicker datePicker;
    private TextField descriptionField;
    private TextField searchField;

    private Label totalLabel;
    private Label monthTotalLabel;

    private Label foodLabel;
    private Label transportLabel;
    private Label educationLabel;
    private Label shoppingLabel;
    private Label entertainmentLabel;
    private Label otherLabel;

    private static final String DARK = "#172033";
    private static final String BLUE = "#2563EB";
    private static final String GREEN = "#16A34A";
    private static final String RED = "#DC2626";
    private static final String LIGHT_BG = "#F4F7FB";
    private static final String BORDER = "#E2E8F0";
    private static final String TEXT = "#1E293B";
    private static final String MUTED = "#64748B";

    @Override
    public void start(Stage stage) {

        controller = new ExpenseController();

        // ---------------------------------------------------------
        // MAIN ROOT
        // ---------------------------------------------------------

        VBox content = new VBox(20);
        content.setPadding(new Insets(28, 35, 30, 35));
        content.setStyle("-fx-background-color: " + LIGHT_BG + ";");

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);

        // ---------------------------------------------------------
        // HEADER
        // ---------------------------------------------------------

        Label title = new Label("Student Expense Tracker");
        title.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: white;"
        );

        Label subtitle = new Label(
                "Manage your daily expenses and keep track of your spending"
        );

        subtitle.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-text-fill: #CBD5E1;"
        );

        VBox headerText = new VBox(5, title, subtitle);

        HBox header = new HBox(headerText);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(25, 30, 25, 30));

        header.setStyle(
                "-fx-background-color: " + DARK + ";" +
                "-fx-background-radius: 16;"
        );

        // ---------------------------------------------------------
        // SUMMARY CARDS
        // ---------------------------------------------------------

        totalLabel = new Label("₹0.00");
        monthTotalLabel = new Label("₹0.00");

        VBox totalCard = createSummaryCard(
                "Total Expenses",
                totalLabel,
                BLUE
        );

        VBox monthCard = createSummaryCard(
                "This Month",
                monthTotalLabel,
                GREEN
        );

        HBox summaryCards = new HBox(
                18,
                totalCard,
                monthCard
        );

        summaryCards.setFillHeight(true);

        // ---------------------------------------------------------
        // ADD EXPENSE SECTION
        // ---------------------------------------------------------

        Label addTitle = new Label("Add / Manage Expense");

        addTitle.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + TEXT + ";"
        );

        amountField = new TextField();
        amountField.setPromptText("Enter amount");
        amountField.setPrefHeight(40);

        categoryBox = new ComboBox<>();

        categoryBox.getItems().addAll(
                "Food",
                "Transport",
                "Education",
                "Shopping",
                "Entertainment",
                "Other"
        );

        categoryBox.setValue(null);
        categoryBox.setPromptText("Select category");
        categoryBox.setPrefHeight(40);

        datePicker = new DatePicker(LocalDate.now());
        datePicker.setPrefHeight(40);

        descriptionField = new TextField();
        descriptionField.setPromptText(
                "e.g. Lunch, Bus ticket..."
        );
        descriptionField.setPrefHeight(40);

        GridPane form = new GridPane();

        form.setHgap(15);
        form.setVgap(12);

        form.add(
                createFieldLabel("Amount"),
                0,
                0
        );

        form.add(
                amountField,
                1,
                0
        );

        form.add(
                createFieldLabel("Category"),
                2,
                0
        );

        form.add(
                categoryBox,
                3,
                0
        );

        form.add(
                createFieldLabel("Date"),
                0,
                1
        );

        form.add(
                datePicker,
                1,
                1
        );

        form.add(
                createFieldLabel("Description"),
                2,
                1
        );

        form.add(
                descriptionField,
                3,
                1
        );

        ColumnConstraints c1 = new ColumnConstraints();
        c1.setPrefWidth(85);

        ColumnConstraints c2 = new ColumnConstraints();
        c2.setHgrow(Priority.ALWAYS);

        ColumnConstraints c3 = new ColumnConstraints();
        c3.setPrefWidth(90);

        ColumnConstraints c4 = new ColumnConstraints();
        c4.setHgrow(Priority.ALWAYS);

        form.getColumnConstraints().addAll(
                c1,
                c2,
                c3,
                c4
        );

        Button addButton = new Button("+  Add Expense");
        stylePrimaryButton(addButton);

        addButton.setOnAction(
                e -> addExpense()
        );

        VBox formCard = new VBox(
                18,
                addTitle,
                form,
                addButton
        );

        formCard.setPadding(new Insets(22));

        formCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-radius: 14;"
        );

        // ---------------------------------------------------------
        // SEARCH
        // ---------------------------------------------------------

        Label searchTitle = new Label("Search Expenses");

        searchTitle.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + TEXT + ";"
        );

        searchField = new TextField();

        searchField.setPromptText(
                "Search by category or description..."
        );

        searchField.setPrefHeight(40);

        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> {
                    filterExpenses(newValue);
                }
        );

        VBox searchBox = new VBox(
                10,
                searchTitle,
                searchField
        );

        searchBox.setPadding(new Insets(20));

        searchBox.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-radius: 14;"
        );

        // ---------------------------------------------------------
        // CATEGORY SUMMARY
        // ---------------------------------------------------------

        Label categoryTitle = new Label(
                "Spending by Category"
        );

        categoryTitle.setStyle(
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + TEXT + ";"
        );

        foodLabel = createCategoryLabel();
        transportLabel = createCategoryLabel();
        educationLabel = createCategoryLabel();
        shoppingLabel = createCategoryLabel();
        entertainmentLabel = createCategoryLabel();
        otherLabel = createCategoryLabel();

        HBox categoryRow = new HBox(
                12,
                createCategoryCard(
                        "Food",
                        foodLabel
                ),
                createCategoryCard(
                        "Transport",
                        transportLabel
                ),
                createCategoryCard(
                        "Education",
                        educationLabel
                ),
                createCategoryCard(
                        "Shopping",
                        shoppingLabel
                ),
                createCategoryCard(
                        "Entertainment",
                        entertainmentLabel
                ),
                createCategoryCard(
                        "Other",
                        otherLabel
                )
        );

        for (javafx.scene.Node node :
                categoryRow.getChildren()) {

            HBox.setHgrow(
                    node,
                    Priority.ALWAYS
            );
        }

        VBox categorySection = new VBox(
                12,
                categoryTitle,
                categoryRow
        );

        // ---------------------------------------------------------
        // TABLE
        // ---------------------------------------------------------

        table = new TableView<>();

        // Improved row height
        table.setPrefHeight(300);
        table.setFixedCellSize(42);

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN
        );

        // ---------------------------------------------------------
        // AMOUNT COLUMN
        // ---------------------------------------------------------

        TableColumn<Expense, String> amountColumn =
                new TableColumn<>("Amount");

        amountColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        String.format(
                                "₹%.2f",
                                data.getValue().getAmount()
                        )
                )
        );

        amountColumn.setStyle(
                "-fx-alignment: CENTER-RIGHT;"
        );

        // ---------------------------------------------------------
        // CATEGORY COLUMN
        // ---------------------------------------------------------

        TableColumn<Expense, String> categoryColumn =
                new TableColumn<>("Category");

        categoryColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getCategory()
                )
        );

        categoryColumn.setStyle(
                "-fx-alignment: CENTER;"
        );

        // ---------------------------------------------------------
        // DATE COLUMN
        // ---------------------------------------------------------

        TableColumn<Expense, String> dateColumn =
                new TableColumn<>("Date");

        dateColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue()
                                .getExpenseDate()
                                .format(
                                        DateTimeFormatter.ofPattern(
                                                "dd MMM yyyy"
                                        )
                                )
                )
        );

        dateColumn.setStyle(
                "-fx-alignment: CENTER;"
        );

        // ---------------------------------------------------------
        // DESCRIPTION COLUMN
        // ---------------------------------------------------------

        TableColumn<Expense, String> descriptionColumn =
                new TableColumn<>("Description");

        descriptionColumn.setCellValueFactory(
                data -> new SimpleStringProperty(
                        data.getValue().getDescription() == null
                                ? ""
                                : data.getValue().getDescription()
                )
        );

        descriptionColumn.setStyle(
                "-fx-alignment: CENTER-LEFT;"
        );

        // Add columns
        table.getColumns().add(amountColumn);
        table.getColumns().add(categoryColumn);
        table.getColumns().add(dateColumn);
        table.getColumns().add(descriptionColumn);

        table.setStyle(
                "-fx-background-color: white;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-radius: 10;"
        );

        // ---------------------------------------------------------
        // UPDATE / DELETE BUTTONS
        // ---------------------------------------------------------

        Button updateButton =
                new Button("Update Selected");

        styleSecondaryButton(updateButton);

        updateButton.setOnAction(
                e -> updateSelected()
        );

        Button deleteButton =
                new Button("Delete Selected");

        styleDangerButton(deleteButton);

        deleteButton.setOnAction(
                e -> deleteSelected()
        );
        Button exportButton = new Button("Export CSV");
        styleSecondaryButton(exportButton);
        exportButton.setOnAction(e -> exportToCSV());
        HBox actionButtons = new HBox(
                12,
                updateButton,
                deleteButton,
                exportButton
        );

        actionButtons.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox tableCard = new VBox(
                15,
                table,
                actionButtons
        );

        tableCard.setPadding(
                new Insets(20)
        );

        tableCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-radius: 14;"
        );

        // ---------------------------------------------------------
        // ADD EVERYTHING TO ROOT
        // ---------------------------------------------------------

        content.getChildren().addAll(
                header,
                summaryCards,
                formCard,
                searchBox,
                categorySection,
                tableCard
        );

        // ---------------------------------------------------------
        // LOAD DATA
        // ---------------------------------------------------------

        loadExpenses();
        setupRowSelection();

        // ---------------------------------------------------------
        // SCENE
        // ---------------------------------------------------------

        Scene scene = new Scene(
                scrollPane,
                1180,
                850
        );

        stage.setTitle(
                "Student Expense Tracker"
        );

        stage.setScene(scene);

        stage.setMinWidth(1050);
        stage.setMinHeight(750);

        stage.show();

        // Style table column headers after the scene is displayed
        table.lookupAll(
                ".column-header .label"
        ).forEach(node -> {

            node.setStyle(
                    "-fx-font-size: 14px;" +
                    "-fx-font-weight: bold;"
            );
        });
    }

    // =============================================================
    // SUMMARY CARD
    // =============================================================

    private VBox createSummaryCard(
            String titleText,
            Label valueLabel,
            String accent
    ) {

        Label title = new Label(
                titleText
        );

        title.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-text-fill: " + MUTED + ";"
        );

        valueLabel.setStyle(
                "-fx-font-size: 26px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + accent + ";"
        );

        VBox card = new VBox(
                8,
                title,
                valueLabel
        );

        card.setPadding(
                new Insets(20)
        );

        card.setPrefWidth(250);

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-radius: 14;"
        );

        return card;
    }

    // =============================================================
    // CATEGORY CARD
    // =============================================================

    private VBox createCategoryCard(
            String category,
            Label amountLabel
    ) {

        Label title = new Label(
                category
        );

        title.setStyle(
                "-fx-font-size: 12px;" +
                "-fx-text-fill: " + MUTED + ";"
        );

        amountLabel.setStyle(
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + TEXT + ";"
        );

        VBox card = new VBox(
                5,
                title,
                amountLabel
        );

        card.setPadding(
                new Insets(14)
        );

        card.setAlignment(
                Pos.CENTER_LEFT
        );

        card.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: " + BORDER + ";" +
                "-fx-border-radius: 10;"
        );

        return card;
    }

    private Label createCategoryLabel() {
        return new Label("₹0.00");
    }

    // =============================================================
    // FIELD LABEL
    // =============================================================

    private Label createFieldLabel(
            String text
    ) {

        Label label = new Label(
                text
        );

        label.setStyle(
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: " + TEXT + ";"
        );

        return label;
    }

    // =============================================================
    // BUTTON STYLES
    // =============================================================

    private void stylePrimaryButton(
            Button button
    ) {

        button.setPrefHeight(42);
        button.setPrefWidth(150);

        button.setStyle(
                "-fx-background-color: " + BLUE + ";" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 14px;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );
    }

    private void styleSecondaryButton(
            Button button
    ) {

        button.setPrefHeight(40);

        button.setStyle(
                "-fx-background-color: #E8EEF9;" +
                "-fx-text-fill: " + BLUE + ";" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );
    }

    private void styleDangerButton(
            Button button
    ) {

        button.setPrefHeight(40);

        button.setStyle(
                "-fx-background-color: #FEE2E2;" +
                "-fx-text-fill: " + RED + ";" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );
    }

    // =============================================================
    // ADD EXPENSE
    // =============================================================

    private void addExpense() {

        try {

            double amount =
                    Double.parseDouble(
                            amountField.getText().trim()
                    );

            if (amount <= 0) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Amount",
                        "Amount must be greater than zero."
                );

                return;
            }

            String category =
                    categoryBox.getValue();

            if (category == null ||
                    category.trim().isEmpty()) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Category",
                        "Please select an expense category."
                );

                return;
            }

            LocalDate date =
                    datePicker.getValue();

            String description =
                    descriptionField
                            .getText()
                            .trim();

            if (date == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Date",
                        "Please select a date."
                );

                return;
            }

            controller.addExpense(
                    amount,
                    category,
                    date,
                    description
            );

            clearFields();
            loadExpenses();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Expense Added",
                    "Expense added successfully."
            );

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Amount",
                    "Please enter a valid number."
            );
        }
    }

    // =============================================================
    // UPDATE EXPENSE
    // =============================================================

    private void updateSelected() {

        Expense selected =
                table.getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "No Expense Selected",
                    "Please select an expense from the table."
            );

            return;
        }

        try {

            double amount =
                    Double.parseDouble(
                            amountField.getText().trim()
                    );

            // Validate amount
            if (amount <= 0) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Invalid Amount",
                        "Amount must be greater than zero."
                );

                return;
            }

            String category =
                    categoryBox.getValue();

            LocalDate date =
                    datePicker.getValue();

            // Validate category
            if (category == null ||
                    category.trim().isEmpty()) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Category",
                        "Please select an expense category."
                );

                return;
            }

            // Validate date
            if (date == null) {

                showAlert(
                        Alert.AlertType.WARNING,
                        "Missing Date",
                        "Please select a date."
                );

                return;
            }

            String description =
                    descriptionField
                            .getText()
                            .trim();

            controller.updateExpense(
                    selected.getId(),
                    amount,
                    category,
                    date,
                    description
            );

            clearFields();
            loadExpenses();

            showAlert(
                    Alert.AlertType.INFORMATION,
                    "Expense Updated",
                    "Expense updated successfully."
            );

        } catch (NumberFormatException e) {

            showAlert(
                    Alert.AlertType.ERROR,
                    "Invalid Amount",
                    "Please enter a valid number."
            );
        }
    }

    // =============================================================
    // DELETE EXPENSE
    // =============================================================

    private void deleteSelected() {

        Expense selected =
                table.getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            showAlert(
                    Alert.AlertType.WARNING,
                    "No Expense Selected",
                    "Please select an expense from the table."
            );

            return;
        }

        Alert confirmation =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        confirmation.setTitle(
                "Delete Expense"
        );

        confirmation.setHeaderText(
                "Delete this expense?"
        );

        confirmation.setContentText(
                "Amount: ₹" +
                String.format(
                        "%.2f",
                        selected.getAmount()
                ) +
                "\nCategory: " +
                selected.getCategory()
        );

        if (confirmation.showAndWait().orElse(
                ButtonType.CANCEL
        ) == ButtonType.OK) {

            controller.deleteExpense(
                    selected.getId()
            );

            clearFields();
            loadExpenses();
        }
    }

    // =============================================================
    // LOAD EXPENSES
    // =============================================================

    private void loadExpenses() {

        expenseList =
                FXCollections.observableArrayList(
                        controller.getAllExpenses()
                );

        table.setItems(
                expenseList
        );

        calculateTotal(
                expenseList
        );

        updateSummary();
    }

    // =============================================================
    // SEARCH / FILTER
    // =============================================================

    private void filterExpenses(
            String searchText
    ) {

        if (searchText == null ||
                searchText.trim().isEmpty()) {

            table.setItems(
                    expenseList
            );

            calculateTotal(
                    expenseList
            );

            return;
        }

        String search =
                searchText
                        .trim()
                        .toLowerCase();

        ObservableList<Expense> filteredList =
                FXCollections.observableArrayList();

        for (Expense expense :
                expenseList) {

            String category =
                    expense.getCategory()
                            .toLowerCase();

            String description =
                    expense.getDescription() == null
                            ? ""
                            : expense.getDescription()
                                    .toLowerCase();

            if (category.contains(search) ||
                    description.contains(search)) {

                filteredList.add(
                        expense
                );
            }
        }

        table.setItems(
                filteredList
        );

        calculateTotal(
                filteredList
        );
    }

    // =============================================================
    // TOTAL
    // =============================================================

    private void calculateTotal(
            ObservableList<Expense> expenses
    ) {

        double total = 0;

        for (Expense expense :
                expenses) {

            total += expense.getAmount();
        }

        totalLabel.setText(
                String.format(
                        "₹%.2f",
                        total
                )
        );
    }

    // =============================================================
    // SUMMARY
    // =============================================================

    private void updateSummary() {

        foodLabel.setText(
                formatAmount(
                        controller.getTotalByCategory(
                                "Food"
                        )
                )
        );

        transportLabel.setText(
                formatAmount(
                        controller.getTotalByCategory(
                                "Transport"
                        )
                )
        );

        educationLabel.setText(
                formatAmount(
                        controller.getTotalByCategory(
                                "Education"
                        )
                )
        );

        shoppingLabel.setText(
                formatAmount(
                        controller.getTotalByCategory(
                                "Shopping"
                        )
                )
        );

        entertainmentLabel.setText(
                formatAmount(
                        controller.getTotalByCategory(
                                "Entertainment"
                        )
                )
        );

        otherLabel.setText(
                formatAmount(
                        controller.getTotalByCategory(
                                "Other"
                        )
                )
        );

        updateMonthlyTotal();
    }

    private String formatAmount(
            double amount
    ) {

        return String.format(
                "₹%.2f",
                amount
        );
    }

    // =============================================================
    // MONTHLY TOTAL
    // =============================================================

    private void updateMonthlyTotal() {

        YearMonth currentMonth =
                YearMonth.now();

        double total = 0;

        for (Expense expense :
                expenseList) {

            LocalDate date =
                    expense.getExpenseDate();

            if (date != null &&
                    YearMonth.from(date)
                            .equals(currentMonth)) {

                total += expense.getAmount();
            }
        }

        monthTotalLabel.setText(
                String.format(
                        "₹%.2f",
                        total
                )
        );
    }

    // =============================================================
    // CLEAR FIELDS
    // =============================================================

    private void clearFields() {

        amountField.clear();

        categoryBox.setValue(null);
        categoryBox.setPromptText(
                "Select category"
        );

        datePicker.setValue(
                LocalDate.now()
        );

        descriptionField.clear();
    }

    // =============================================================
    // ALERT
    // =============================================================

    private void showAlert(
            Alert.AlertType type,
            String title,
            String message
    ) {

        Alert alert =
                new Alert(type);

        alert.setTitle(title);

        alert.setHeaderText(null);

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    // =============================================================
    // TABLE ROW SELECTION
    // =============================================================

    private void setupRowSelection() {

        table.getSelectionModel()
                .selectedItemProperty()
                .addListener(
                        (observable,
                         oldValue,
                         selected) -> {

                            if (selected != null) {

                                amountField.setText(
                                        String.valueOf(
                                                selected.getAmount()
                                        )
                                );

                                categoryBox.setValue(
                                        selected.getCategory()
                                );

                                datePicker.setValue(
                                        selected.getExpenseDate()
                                );

                                descriptionField.setText(
                                        selected.getDescription()
                                                == null
                                                ? ""
                                                : selected
                                                        .getDescription()
                                );
                            }
                        }
                );
    }

    @Override
    public void init() {
        // Nothing required here
    }

    public static void main(
            String[] args
    ) {

        launch(args);
    }
    private void exportToCSV() {

    List<Expense> expenses = controller.getAllExpenses();

    try (java.io.PrintWriter writer =
                 new java.io.PrintWriter("expenses.csv")) {

        writer.println("Amount,Category,Date,Description");

        for (Expense expense : expenses) {

            writer.println(
                    expense.getAmount() + "," +
                    expense.getCategory() + "," +
                    expense.getExpenseDate() + "," +
                    expense.getDescription()
            );
        }

        showAlert(
        Alert.AlertType.INFORMATION,
        "Export Successful",
        "Expenses exported successfully to expenses.csv"
);

    } catch (java.io.FileNotFoundException e) {

        showAlert(
        Alert.AlertType.ERROR,
        "Export Failed",
        "Could not create CSV file."
);
    }
}
}