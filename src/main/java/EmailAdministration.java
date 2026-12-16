import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import jakarta.mail.Session;
import jakarta.mail.Transport;


public class EmailAdministration extends JFrame {

    // Application components

    private JTextField nameField;
    private JTextField alternateEmailField;

    private JComboBox<String> departmentBox;
    private JComboBox<Integer> storageBox;

    private JTable employeeTable;

    private DefaultTableModel tableModel;

    private JLabel statusLabel;

    // Store employee information
    private final List<Employee> employees = new ArrayList<>();

    // Email domain
    private static final String DOMAIN = "company.local";


    // Constructor

    public EmailAdministration() {

        setTitle("Email Administration System");

        setSize(1100, 650);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLocationRelativeTo(null);

        setLayout(new BorderLayout(15, 15));

        // Heading

        JLabel heading = new JLabel(
                "EMAIL ADMINISTRATION SYSTEM",
                SwingConstants.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 25));

        heading.setForeground(Color.WHITE);

        heading.setOpaque(true);

        heading.setBackground(new Color(35, 55, 90));

        heading.setBorder(
                BorderFactory.createEmptyBorder(20, 10, 20, 10)
        );

        add(heading, BorderLayout.NORTH);


        // Main panel

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );


        // Employee form

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 10, 15));

        formPanel.setBorder(
                BorderFactory.createTitledBorder("Employee Account Details")
        );


        nameField = new JTextField();

        alternateEmailField = new JTextField();


        departmentBox = new JComboBox<>(
                new String[]{
                        "IT",
                        "HR",
                        "Finance",
                        "Marketing",
                        "Sales",
                        "Operations"
                }
        );


        storageBox = new JComboBox<>(
                new Integer[]{5, 10, 15, 20, 25, 50, 100}
        );


        formPanel.add(new JLabel("Employee Name:"));

        formPanel.add(nameField);


        formPanel.add(new JLabel("Department:"));

        formPanel.add(departmentBox);


        formPanel.add(new JLabel("Alternate Email:"));

        formPanel.add(alternateEmailField);


        formPanel.add(new JLabel("Mailbox Capacity (GB):"));

        formPanel.add(storageBox);


        JButton createButton = new JButton("Create Email Account");

        JButton clearButton = new JButton("Clear Form");


        formPanel.add(createButton);

        formPanel.add(clearButton);


        // SMTP information button

        JButton smtpButton = new JButton("Verify SMTP Credentials");

        formPanel.add(smtpButton);


        JLabel domainLabel = new JLabel(
                "Company Domain: " + DOMAIN
        );

        domainLabel.setFont(
                new Font("Arial", Font.BOLD, 13)
        );

        formPanel.add(domainLabel);


        mainPanel.add(formPanel, BorderLayout.NORTH);


        // Employee table

        String[] columns = {
                "Employee Name",
                "Department",
                "Company Email",
                "Alternate Email",
                "Storage (GB)"
        };


        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }

        };


        employeeTable = new JTable(tableModel);

        employeeTable.setRowHeight(28);

        employeeTable.setFont(
                new Font("Arial", Font.PLAIN, 13)
        );


        JScrollPane scrollPane = new JScrollPane(employeeTable);

        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Employee Email Accounts")
        );


        mainPanel.add(scrollPane, BorderLayout.CENTER);


        // Bottom buttons

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 15, 10)
        );


        JButton viewButton = new JButton("View Account Details");

        JButton deleteButton = new JButton("Delete Account");


        buttonPanel.add(viewButton);

        buttonPanel.add(deleteButton);


        mainPanel.add(buttonPanel, BorderLayout.SOUTH);


        add(mainPanel, BorderLayout.CENTER);


        // Status bar

        statusLabel = new JLabel("System Ready");

        statusLabel.setBorder(
                BorderFactory.createEmptyBorder(10, 15, 10, 15)
        );

        add(statusLabel, BorderLayout.SOUTH);


        // Button actions


        createButton.addActionListener(e -> createAccount());

        clearButton.addActionListener(e -> clearForm());

        viewButton.addActionListener(e -> viewAccount());

        deleteButton.addActionListener(e -> deleteAccount());

        smtpButton.addActionListener(e -> verifySMTP());

    }


    // Generate secure random password

    private String generatePassword() {

        String characters =
                "ABCDEFGHIJKLMNOPQRSTUVWXYZ" +
                        "abcdefghijklmnopqrstuvwxyz" +
                        "0123456789" +
                        "!@#$%&*";

        SecureRandom random = new SecureRandom();

        StringBuilder password = new StringBuilder();

        for (int i = 0; i < 14; i++) {

            int index = random.nextInt(characters.length());

            password.append(characters.charAt(index));

        }

        return password.toString();

    }


    // Generate company email

    private String generateEmail(String name, String department) {

        String cleanName = name.toLowerCase()
                .trim()
                .replaceAll("[^a-z0-9]+", ".");

        cleanName = cleanName.replaceAll("^\\.|\\.$", "");

        String baseEmail =
                cleanName + "." + department.toLowerCase();

        String email = baseEmail + "@" + DOMAIN;

        int count = 1;

        while (emailExists(email)) {

            email = baseEmail + count + "@" + DOMAIN;

            count++;

        }

        return email;

    }


    // Check whether email already exists

    private boolean emailExists(String email) {

        for (Employee employee : employees) {

            if (employee.email.equalsIgnoreCase(email)) {

                return true;

            }

        }

        return false;

    }


    // Create employee account

    private void createAccount() {

        String name = nameField.getText().trim();

        String alternateEmail =
                alternateEmailField.getText().trim();

        String department =
                departmentBox.getSelectedItem().toString();

        int storage =
                (Integer) storageBox.getSelectedItem();


        // Validate employee name

        if (name.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter employee name."
            );

            return;

        }


        if (!name.matches("[a-zA-Z][a-zA-Z .'-]*")) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid employee name."
            );

            return;

        }


        // Validate alternate email

        if (!alternateEmail.isEmpty() &&
                !alternateEmail.matches(
                        "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
                )) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter a valid alternate email."
            );

            return;

        }


        // Generate email and password

        String companyEmail =
                generateEmail(name, department);

        String password = generatePassword();


        // Create employee object

        Employee employee = new Employee(
                name,
                department,
                companyEmail,
                alternateEmail,
                password,
                storage
        );


        employees.add(employee);


        // Add employee to table

        Object[] row = {

                employee.name,

                employee.department,

                employee.email,

                employee.alternateEmail,

                employee.storage

        };


        tableModel.addRow(row);


        // Display account information

        JOptionPane.showMessageDialog(

                this,

                "EMAIL ACCOUNT CREATED SUCCESSFULLY!\n\n" +

                        "Employee Name: " + name + "\n" +

                        "Department: " + department + "\n" +

                        "Company Email: " + companyEmail + "\n" +

                        "Alternate Email: " + alternateEmail + "\n" +

                        "Mailbox Capacity: " + storage + " GB\n\n" +

                        "Temporary Password: " + password +

                        "\n\nPlease store the password securely.",

                "Account Created",

                JOptionPane.INFORMATION_MESSAGE

        );


        statusLabel.setText(
                "Account created successfully: " + companyEmail
        );


        clearForm();

    }


    // Clear input fields

    private void clearForm() {

        nameField.setText("");

        alternateEmailField.setText("");

        departmentBox.setSelectedIndex(0);

        storageBox.setSelectedIndex(0);

    }


    // View selected employee account

    private void viewAccount() {

        int selectedRow = employeeTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an employee."
            );

            return;

        }


        Employee employee = employees.get(selectedRow);


        JOptionPane.showMessageDialog(

                this,

                "EMPLOYEE ACCOUNT DETAILS\n\n" +

                        "Name: " + employee.name + "\n" +

                        "Department: " + employee.department + "\n" +

                        "Company Email: " + employee.email + "\n" +

                        "Alternate Email: " + employee.alternateEmail + "\n" +

                        "Mailbox Capacity: " + employee.storage + " GB",

                "Account Details",

                JOptionPane.INFORMATION_MESSAGE

        );

    }


    // Delete employee account

    private void deleteAccount() {

        int selectedRow = employeeTable.getSelectedRow();


        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select an account to delete."
            );

            return;

        }


        int confirmation = JOptionPane.showConfirmDialog(

                this,

                "Are you sure you want to delete this account?",

                "Confirm Deletion",

                JOptionPane.YES_NO_OPTION

        );


        if (confirmation == JOptionPane.YES_OPTION) {

            employees.remove(selectedRow);

            tableModel.removeRow(selectedRow);


            statusLabel.setText("Account deleted successfully.");

        }

    }


    // Verify SMTP server credentials using Jakarta Mail

    private void verifySMTP() {

        JTextField hostField = new JTextField("smtp.gmail.com");

        JTextField portField = new JTextField("587");

        JTextField usernameField = new JTextField();

        JPasswordField passwordField = new JPasswordField();


        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));


        panel.add(new JLabel("SMTP Host:"));

        panel.add(hostField);


        panel.add(new JLabel("SMTP Port:"));

        panel.add(portField);


        panel.add(new JLabel("Email Address:"));

        panel.add(usernameField);


        panel.add(new JLabel("App Password:"));

        panel.add(passwordField);


        int result = JOptionPane.showConfirmDialog(

                this,

                panel,

                "SMTP Configuration",

                JOptionPane.OK_CANCEL_OPTION

        );


        if (result != JOptionPane.OK_OPTION) {

            return;

        }


        String host = hostField.getText().trim();

        String username = usernameField.getText().trim();

        String password = new String(
                passwordField.getPassword()
        );


        int port;


        try {

            port = Integer.parseInt(
                    portField.getText().trim()
            );

            if (port < 1 || port > 65535) {

                throw new NumberFormatException();

            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                    this,
                    "Enter a valid SMTP port."
            );

            return;

        }


        if (host.isEmpty() || username.isEmpty() || password.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please fill all SMTP fields."
            );

            return;

        }


        Properties properties = new Properties();


        properties.put("mail.smtp.host", host);

        properties.put("mail.smtp.port", String.valueOf(port));

        properties.put("mail.smtp.auth", "true");

        properties.put("mail.smtp.starttls.enable", "true");

        properties.put("mail.smtp.starttls.required", "true");

        properties.put("mail.smtp.connectiontimeout", "10000");

        properties.put("mail.smtp.timeout", "10000");


        try {

            Session session = Session.getInstance(properties);


            Transport transport = session.getTransport("smtp");


            transport.connect(host, port, username, password);


            transport.close();


            JOptionPane.showMessageDialog(

                    this,

                    "SMTP CONNECTION SUCCESSFUL!\n\n" +

                            "SMTP Host: " + host + "\n" +

                            "Email: " + username + "\n\n" +

                            "Authentication successful.",

                    "SMTP Verified",

                    JOptionPane.INFORMATION_MESSAGE

            );


            statusLabel.setText("SMTP authentication successful.");


        } catch (Exception ex) {


            JOptionPane.showMessageDialog(

                    this,

                    "SMTP VERIFICATION FAILED!\n\n" +

                            "Reason: " + ex.getMessage(),

                    "SMTP Error",

                    JOptionPane.ERROR_MESSAGE

            );


            statusLabel.setText("SMTP verification failed.");

        }

    }


    // Employee class

    static class Employee {

        String name;

        String department;

        String email;

        String alternateEmail;

        String password;

        int storage;


        Employee(

                String name,

                String department,

                String email,

                String alternateEmail,

                String password,

                int storage

        ) {

            this.name = name;

            this.department = department;

            this.email = email;

            this.alternateEmail = alternateEmail;

            this.password = password;

            this.storage = storage;

        }

    }


    // Main method

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            EmailAdministration application =
                    new EmailAdministration();

            application.setVisible(true);

        });

    }

}