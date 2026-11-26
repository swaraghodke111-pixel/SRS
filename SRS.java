
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class SRS extends JFrame {

    JTextField idField, nameField, ageField;
    JTextField emailField, phoneField, searchField;

    JComboBox<String> genderBox, courseBox;

    JTable studentTable;
    DefaultTableModel tableModel;

    ArrayList<String> registeredIds = new ArrayList<>();

    public SRS() {

        setTitle("Student Registration System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 15));

        JLabel heading = new JLabel(
            "STUDENT REGISTRATION SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(Color.WHITE);
        heading.setOpaque(true);
        heading.setBackground(new Color(35, 55, 85));
        heading.setPreferredSize(new Dimension(1000, 65));

        add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(8, 2, 10, 12));

        formPanel.setBorder(
            BorderFactory.createTitledBorder("Student Details")
        );

        formPanel.setPreferredSize(new Dimension(350, 400));

        idField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        emailField = new JTextField();
        phoneField = new JTextField();

        genderBox = new JComboBox<>(
            new String[]{"Male", "Female", "Other"}
        );

        courseBox = new JComboBox<>(
            new String[]{
                "B.Tech IT",
                "B.Tech Computer",
                "BCA",
                "MCA",
                "BBA",
                "Other"
            }
        );

        formPanel.add(new JLabel("Student ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Full Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);

        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderBox);

        formPanel.add(new JLabel("Email:"));
        formPanel.add(emailField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Course:"));
        formPanel.add(courseBox);

        JButton addButton = new JButton("Register Student");
        JButton clearButton = new JButton("Clear Form");

        formPanel.add(addButton);
        formPanel.add(clearButton);

        add(formPanel, BorderLayout.WEST);

        String[] columns = {
            "ID", "Name", "Age", "Gender",
            "Email", "Phone", "Course"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        studentTable = new JTable(tableModel);
        studentTable.setRowHeight(28);
        studentTable.setFont(new Font("Arial", Font.PLAIN, 13));

        JScrollPane scrollPane = new JScrollPane(studentTable);

        JPanel rightPanel = new JPanel(new BorderLayout(10, 10));

        rightPanel.setBorder(
            BorderFactory.createTitledBorder("Registered Students")
        );

        rightPanel.add(scrollPane, BorderLayout.CENTER);

        // Search and Delete
        JPanel controlPanel = new JPanel(new FlowLayout());

        searchField = new JTextField(12);

        JButton searchButton = new JButton("Search ID");
        JButton deleteButton = new JButton("Delete Selected");

        controlPanel.add(new JLabel("Student ID:"));
        controlPanel.add(searchField);
        controlPanel.add(searchButton);
        controlPanel.add(deleteButton);

        rightPanel.add(controlPanel, BorderLayout.SOUTH);

        add(rightPanel, BorderLayout.CENTER);

        addButton.addActionListener(e -> registerStudent());

        clearButton.addActionListener(e -> clearForm());

        searchButton.addActionListener(e -> searchStudent());

        deleteButton.addActionListener(e -> deleteStudent());

        setVisible(true);
    }

    void registerStudent() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String age = ageField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();

        String gender = genderBox.getSelectedItem().toString();
        String course = courseBox.getSelectedItem().toString();

        if (id.isEmpty() || name.isEmpty() ||
            age.isEmpty() || email.isEmpty() ||
            phone.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all fields!"
            );
            return;
        }

        if (registeredIds.contains(id)) {
            JOptionPane.showMessageDialog(
                this, "Student ID already exists!"
            );
            return;
        }

        try {
            int studentAge = Integer.parseInt(age);

            if (studentAge <= 0 || studentAge > 120) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid age!"
                );
                return;
            }

            if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid email address!"
                );
                return;
            }

            if (!phone.matches("[0-9]{10}")) {
                JOptionPane.showMessageDialog(
                    this, "Enter a valid 10-digit phone number!"
                );
                return;
            }

            tableModel.addRow(new Object[]{
                id, name, age, gender, email, phone, course
            });

            registeredIds.add(id);

            JOptionPane.showMessageDialog(
                this, "Student Registered Successfully!"
            );

            clearForm();

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this, "Age must be a number!"
            );
        }
    }

    void clearForm() {

        idField.setText("");
        nameField.setText("");
        ageField.setText("");
        emailField.setText("");
        phoneField.setText("");

        genderBox.setSelectedIndex(0);
        courseBox.setSelectedIndex(0);
    }

    void searchStudent() {

        String searchId = searchField.getText().trim();

        if (searchId.isEmpty()) {
            JOptionPane.showMessageDialog(
                this, "Enter Student ID to search!"
            );
            return;
        }

        for (int i = 0; i < tableModel.getRowCount(); i++) {

            String id = tableModel.getValueAt(i, 0).toString();

            if (id.equalsIgnoreCase(searchId)) {

                studentTable.setRowSelectionInterval(i, i);

                JOptionPane.showMessageDialog(
                    this, "Student Found!"
                );
                return;
            }
        }

        JOptionPane.showMessageDialog(
            this, "Student Not Found!"
        );
    }

    void deleteStudent() {

        int selectedRow = studentTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                this, "Please select a student first!"
            );
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this student?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (confirm == JOptionPane.YES_OPTION) {

            String id = tableModel.getValueAt(
                selectedRow, 0
            ).toString();

            registeredIds.remove(id);
            tableModel.removeRow(selectedRow);

            JOptionPane.showMessageDialog(
                this, "Student Deleted Successfully!"
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() ->
            new SRS()
        );
    }
}
