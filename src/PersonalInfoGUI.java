import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;

public class PersonalInfoGUI extends JFrame {

    JTextField tfName, tfAge, tfAddress;
    JButton btnAdd, btnUpdate, btnDelete, btnReset;
    JTable table;
    DefaultTableModel model;
    int selectedID = -1;
    InfoDAO dao = new InfoDAO();

    public PersonalInfoGUI() {
        setTitle("Personal Info System");
        setSize(650, 450);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        JLabel lblName = new JLabel("Name:");
        lblName.setBounds(20, 20, 80, 25);
        add(lblName);

        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(20, 50, 80, 25);
        add(lblAge);

        JLabel lblAddress = new JLabel("Address:");
        lblAddress.setBounds(20, 80, 100, 25);
        add(lblAddress);

        // TextFields
        tfName = new JTextField();
        tfName.setBounds(120, 20, 150, 25);
        add(tfName);

        tfAge = new JTextField();
        tfAge.setBounds(120, 50, 150, 25);
        add(tfAge);

        tfAddress = new JTextField();
        tfAddress.setBounds(120, 80, 150, 25);
        add(tfAddress);

        // Buttons
        btnAdd = new JButton("Add");
        btnAdd.setBounds(300, 20, 100, 25);
        add(btnAdd);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(300, 50, 100, 25);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(300, 80, 100, 25);
        add(btnDelete);

        btnReset = new JButton("Reset All");
        btnReset.setBounds(420, 50, 120, 25);
        add(btnReset);

        // Table
        table = new JTable();
        model = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Address"}, 0) {
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table.setModel(model);
        JScrollPane scroll = new JScrollPane(table);
        scroll.setBounds(20, 150, 600, 230);
        add(scroll);

        // Table row click
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent evt) {
                int row = table.getSelectedRow();
                if (row >= 0) {
                    selectedID = Integer.parseInt(table.getValueAt(row, 0).toString());
                    tfName.setText(table.getValueAt(row, 1).toString());
                    tfAge.setText(table.getValueAt(row, 2).toString());
                    tfAddress.setText(table.getValueAt(row, 3).toString());
                }
            }
        });

        // Button actions
        btnAdd.addActionListener(e -> addRecord());
        btnUpdate.addActionListener(e -> updateRecord());
        btnDelete.addActionListener(e -> deleteRecord());
        btnReset.addActionListener(e -> resetAll());

        // Load records initially
        dao.viewRecords(model);

        setVisible(true);
    }

    private void addRecord() {
        String name = tfName.getText().trim();
        String ageText = tfAge.getText().trim();
        String address = tfAddress.getText().trim();

        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name required");
            return;
        }

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid age");
            return;
        }

        dao.addRecord(name, age, address);
        clearFields();
        dao.viewRecords(model);
    }

    private void updateRecord() {
        if (selectedID == -1) {
            JOptionPane.showMessageDialog(this, "Select a record first");
            return;
        }

        String name = tfName.getText().trim();
        String ageText = tfAge.getText().trim();
        String address = tfAddress.getText().trim();

        int age;
        try {
            age = Integer.parseInt(ageText);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid age");
            return;
        }

        dao.updateRecord(selectedID, name, age, address);
        clearFields();
        dao.viewRecords(model);
        selectedID = -1;
    }

    private void deleteRecord() {
        if (selectedID == -1) {
            JOptionPane.showMessageDialog(this, "Select a record first");
            return;
        }

        dao.deleteRecord(selectedID);
        clearFields();
        dao.viewRecords(model);
        selectedID = -1;
    }

    private void resetAll() {
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete ALL records?",
                "Confirm Reset",
                JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            dao.resetTable();
            dao.viewRecords(model);
            clearFields();
            selectedID = -1;
        }
    }

    private void clearFields() {
        tfName.setText("");
        tfAge.setText("");
        tfAddress.setText("");
    }

    public static void main(String[] args) {
        new PersonalInfoGUI();
    }
}
