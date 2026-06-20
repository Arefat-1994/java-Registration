package Regs;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class Regstration extends JFrame {
    private JButton createTableButton, insertDataButton;

    public EmployeeDatabaseApp() {
        setTitle("Employee Database");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        createTableButton = new JButton("Create Employee Table");
        insertDataButton = new JButton("Insert Sample Data");

        add(createTableButton);
        add(insertDataButton);

        createTableButton.addActionListener(e -> createTable());
        insertDataButton.addActionListener(e -> insertSampleData());
    }

    private void createTable() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db", "root", "password");
             Statement stmt = conn.createStatement()) {
            String sql = "CREATE TABLE IF NOT EXISTS employees (" +
                    "employee_id INT PRIMARY KEY AUTO_INCREMENT," +
                    "name VARCHAR(100)," +
                    "department VARCHAR(50)," +
                    "salary DOUBLE)";
            stmt.executeUpdate(sql);
            JOptionPane.showMessageDialog(this, "Employee table created successfully!");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    private void insertSampleData() {
        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/employee_db", "root", "password");
             Statement stmt = conn.createStatement()) {
            String sql = "INSERT INTO employees (name, department, salary) VALUES " +
                    "('Alice', 'HR', 50000), ('Bob', 'IT', 60000), " +
                    "('Charlie', 'Finance', 55000), ('David', 'IT', 62000), ('Eve', 'Marketing', 58000)";
            stmt.executeUpdate(sql);
            JOptionPane.showMessageDialog(this, "5 records inserted successfully!");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new EmployeeDatabaseApp().setVisible(true));
    }
}


import javax.swing.*;
import java.awt.event.*;

public class CountrySelector extends JFrame {
    private JComboBox<String> countryComboBox;
    private JLabel selectedCountryLabel;

    public CountrySelector() {
        setTitle("Country Selector");
        setSize(300, 150);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new java.awt.FlowLayout());

        String[] countries = {"USA", "UK", "India", "Germany", "France", "Japan", "Canada", "Australia", "China", "Brazil"};
        countryComboBox = new JComboBox<>(countries);
        selectedCountryLabel = new JLabel("Selected Country: ");

        countryComboBox.addActionListener(e -> selectedCountryLabel.setText("Selected Country: " + countryComboBox.getSelectedItem()));

        add(countryComboBox);
        add(selectedCountryLabel);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CountrySelector().setVisible(true));
    }
}



16. Grade Calculator

import javax.swing.*;
import java.awt.event.*;

public class GradeCalculator extends JFrame {
    private JTextField mark1Field, mark2Field, mark3Field;
    private JButton calculateButton;
    private JLabel resultLabel;

    public GradeCalculator() {
        setTitle("Grade Calculator");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new java.awt.FlowLayout());

        mark1Field = new JTextField(5);
        mark2Field = new JTextField(5);
        mark3Field = new JTextField(5);
        calculateButton = new JButton("Calculate");
        resultLabel = new JLabel("Result: ");

        calculateButton.addActionListener(e -> calculateGrade());

        add(new JLabel("Mark 1:"));
        add(mark1Field);
        add(new JLabel("Mark 2:"));
        add(mark2Field);
        add(new JLabel("Mark 3:"));
        add(mark3Field);
        add(calculateButton);
        add(resultLabel);
    }

    private void calculateGrade() {
        int mark1 = Integer.parseInt(mark1Field.getText());
        int mark2 = Integer.parseInt(mark2Field.getText());
        int mark3 = Integer.parseInt(mark3Field.getText());
        int avg = (mark1 + mark2 + mark3) / 3;

        char grade;
        if (avg >= 90) grade = 'A';
        else if (avg >= 80) grade = 'B';
        else if (avg >= 70) grade = 'C';
        else if (avg >= 60) grade = 'D';
        else grade = 'F';

        resultLabel.setText("Average: " + avg + ", Grade: " + grade);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GradeCalculator().setVisible(true));
    }
}

17. Student Registration Form (PostgreSQL + Swing)

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StudentRegistration extends JFrame {
    private JTextField nameField, rollField, ageField, courseField;
    private JButton submitButton;

    public StudentRegistration() {
        setTitle("Student Registration");
        setSize(300, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        nameField = new JTextField(15);
        rollField = new JTextField(15);
        ageField = new JTextField(5);
        courseField = new JTextField(10);
        submitButton = new JButton("Submit");

        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Roll No:"));
        add(rollField);
        add(new JLabel("Age:"));
        add(ageField);
        add(new JLabel("Course:"));
        add(courseField);
        add(submitButton);

        submitButton.addActionListener(e -> storeStudentData());
    }

    private void storeStudentData() {
        try (Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/student_db", "postgres", "password");
             PreparedStatement pstmt = conn.prepareStatement("INSERT INTO students (name, roll_no, age, course) VALUES (?, ?, ?, ?)")) {
            pstmt.setString(1, nameField.getText());
            pstmt.setString(2, rollField.getText());
            pstmt.setInt(3, Integer.parseInt(ageField.getText()));
            pstmt.setString(4, courseField.getText());
            pstmt.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student Registered!");
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentRegistration().setVisible(true));
    }
}



