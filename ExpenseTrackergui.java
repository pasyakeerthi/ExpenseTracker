import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ExpenseTrackergui {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel("javax.swing.plaf.nimbus.NimbusLookAndFeel");
        } catch (Exception e) {}

        JFrame frame = new JFrame("Expense Tracker");
        frame.setSize(750, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        // MAIN PANEL
        JPanel mainPanel=new JPanel(new BorderLayout());
        mainPanel.setBackground(new Color(240, 240, 240));

        // ---------- HEADER ----------
        JLabel header=new JLabel("EXPENSE TRACKER", JLabel.CENTER);
        header.setFont(new Font("Arial", Font.BOLD, 22));
        header.setOpaque(true);
        header.setBackground(new Color(0, 102, 204));
        header.setForeground(Color.WHITE);
        header.setPreferredSize(new Dimension(100, 50));

        mainPanel.add(header, BorderLayout.NORTH);

        // ---------- INPUT PANEL ----------
        JPanel inputPanel=new JPanel(new GridLayout(3, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        inputPanel.setBackground(Color.WHITE);

        String[] months={
                "January", "February", "March", "April",
                "May", "June", "July", "August",
                "September", "October", "November", "December"
        };

        JComboBox<String> month=new JComboBox<>(months);
        JTextField category=new JTextField();
        JTextField amount=new JTextField();

        inputPanel.add(new JLabel("Month"));
        inputPanel.add(month);
        inputPanel.add(new JLabel("Category"));
        inputPanel.add(category);
        inputPanel.add(new JLabel("Amount"));
        inputPanel.add(amount);

        mainPanel.add(inputPanel, BorderLayout.WEST);

        // ---------- TABLE ----------
        DefaultTableModel model=new DefaultTableModel();
        model.addColumn("Month");
        model.addColumn("Category");
        model.addColumn("Amount");

        JTable table=new JTable(model);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);

        mainPanel.add(scroll, BorderLayout.CENTER);

        // ---------- BUTTON PANEL ----------
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(Color.WHITE);

        JButton add = new JButton("Add");
        JButton save = new JButton("Save");
        JButton totalBtn = new JButton("Total");

        add.setBackground(new Color(0, 153, 76));
        add.setForeground(Color.WHITE);

        save.setBackground(new Color(0, 102, 204));
        save.setForeground(Color.WHITE);

        totalBtn.setBackground(new Color(204, 102, 0));
        totalBtn.setForeground(Color.WHITE);

        buttonPanel.add(add);
        buttonPanel.add(save);
        buttonPanel.add(totalBtn);

        mainPanel.add(buttonPanel, BorderLayout.SOUTH);

        // ---------- TOTAL LABEL ----------
        JLabel totalLabel = new JLabel("Total: 0");
        totalLabel.setFont(new Font("Arial", Font.BOLD, 16));
        totalLabel.setHorizontalAlignment(JLabel.CENTER);
        mainPanel.add(totalLabel, BorderLayout.EAST);

        // ---------- DATA ----------
        ArrayList<Expense> expenses = Filemanager.loadExpenses();

        for (Expense e : expenses) {
            model.addRow(new Object[]{e.month, e.category, e.amount});
        }

        // ---------- ACTIONS ----------
        add.addActionListener(e -> {

            String m = (String) month.getSelectedItem();
            String c = category.getText();
            double a = Double.parseDouble(amount.getText());

            Expense exp = new Expense(m, c, a);
            expenses.add(exp);

            model.addRow(new Object[]{m, c, a});

            category.setText("");
            amount.setText("");
        });

        save.addActionListener(e -> {
            Filemanager.saveExpenses(expenses);
            JOptionPane.showMessageDialog(frame, "Saved Successfully");
        });

        totalBtn.addActionListener(e -> {

            double total = 0;

            for (Expense ex : expenses) {
                total += ex.amount;
            }

            totalLabel.setText("Total: " + total);
        });

        frame.add(mainPanel);
        frame.setVisible(true);
    }
}