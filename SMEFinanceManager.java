import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;

public class SMEFinanceManager extends JFrame {

    private DefaultTableModel model;
    private JTable table;
    private JLabel totalIncomeLabel;
    private JLabel totalExpenseLabel;
    private JLabel balanceLabel;

    public SMEFinanceManager() {
        setTitle("💰 SME Finance Manager");
        setSize(1000, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- Top Panel: Summary ---
        JPanel summaryPanel = new JPanel(new GridLayout(1, 3, 20, 10));
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        summaryPanel.setBackground(new Color(45, 62, 80));

        totalIncomeLabel = createSummaryLabel("Total Income: $0", new Color(39, 174, 96));
        totalExpenseLabel = createSummaryLabel("Total Expenses: $0", new Color(192, 57, 43));
        balanceLabel = createSummaryLabel("Balance: $0", new Color(241, 196, 15));

        summaryPanel.add(totalIncomeLabel);
        summaryPanel.add(totalExpenseLabel);
        summaryPanel.add(balanceLabel);

        add(summaryPanel, BorderLayout.NORTH);

        // --- Center Panel: Table ---
        model = new DefaultTableModel(new Object[]{"Type", "Description", "Amount"}, 0);
        table = new JTable(model);

        // Increase row height
        table.setRowHeight(35);

        // Set custom fonts
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 18));
        table.getTableHeader().setBackground(new Color(52, 152, 219));
        table.getTableHeader().setForeground(Color.white);

        // Adjust column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(120); // Type
        table.getColumnModel().getColumn(1).setPreferredWidth(500); // Description
        table.getColumnModel().getColumn(2).setPreferredWidth(150); // Amount

        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane, BorderLayout.CENTER);

        // --- Bottom Panel: Inputs & Buttons ---
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));

        String[] types = {"Income", "Expense"};
        JComboBox<String> typeCombo = new JComboBox<>(types);
        typeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextField descField = new JTextField(25);
        descField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JTextField amountField = new JTextField(12);
        amountField.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        JButton addBtn = new JButton("➕ Add");
        addBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        addBtn.setBackground(new Color(52, 152, 219));
        addBtn.setForeground(Color.white);

        JButton deleteBtn = new JButton("🗑 Delete Selected");
        deleteBtn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        deleteBtn.setBackground(new Color(231, 76, 60));
        deleteBtn.setForeground(Color.white);

        bottomPanel.add(new JLabel("Type:"));
        bottomPanel.add(typeCombo);
        bottomPanel.add(new JLabel("Description:"));
        bottomPanel.add(descField);
        bottomPanel.add(new JLabel("Amount:"));
        bottomPanel.add(amountField);
        bottomPanel.add(addBtn);
        bottomPanel.add(deleteBtn);

        add(bottomPanel, BorderLayout.SOUTH);

        // --- Button Actions ---
        addBtn.addActionListener(e -> {
            String type = (String) typeCombo.getSelectedItem();
            String desc = descField.getText().trim();
            String amountText = amountField.getText().trim();

            if (desc.isEmpty() || amountText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill all fields!", "Warning", JOptionPane.WARNING_MESSAGE);
                return;
            }

            try {
                double amount = Double.parseDouble(amountText);
                model.addRow(new Object[]{type, desc, amount});
                updateSummary();
                descField.setText("");
                amountField.setText("");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Invalid amount!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        deleteBtn.addActionListener(e -> {
            int selected = table.getSelectedRow();
            if (selected != -1) {
                model.removeRow(selected);
                updateSummary();
            } else {
                JOptionPane.showMessageDialog(this, "Select a row to delete!", "Warning", JOptionPane.WARNING_MESSAGE);
            }
        });

        setVisible(true);
    }

    private JLabel createSummaryLabel(String text, Color bg) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setFont(new Font("Segoe UI", Font.BOLD, 20));
        label.setOpaque(true);
        label.setBackground(bg);
        label.setForeground(Color.white);
        label.setBorder(BorderFactory.createLineBorder(Color.black));
        return label;
    }

    private void updateSummary() {
        double totalIncome = 0;
        double totalExpense = 0;

        for (int i = 0; i < model.getRowCount(); i++) {
            String type = (String) model.getValueAt(i, 0);
            double amount = (double) model.getValueAt(i, 2);
            if (type.equals("Income")) totalIncome += amount;
            else totalExpense += amount;
        }

        totalIncomeLabel.setText("Total Income: $" + String.format("%.2f", totalIncome));
        totalExpenseLabel.setText("Total Expenses: $" + String.format("%.2f", totalExpense));
        balanceLabel.setText("Balance: $" + String.format("%.2f", totalIncome - totalExpense));
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(SMEFinanceManager::new);
    }
}
