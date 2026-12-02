import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;

// Class to store individual student details
class Student {
    String rollNo, name, grade;
    int sub1, sub2, sub3, total;
    double cgpa;
    int rank;

    public Student(String rollNo, String name, int sub1, int sub2, int sub3) {
        this.rollNo = rollNo;
        this.name = name;
        this.sub1 = sub1;
        this.sub2 = sub2;
        this.sub3 = sub3;
        calculateResults();
    }

    private void calculateResults() {
        this.total = sub1 + sub2 + sub3;
        double percentage = total / 3.0;
        this.cgpa = Math.round((percentage / 9.5) * 100.0) / 100.0; // Standard CGPA formula
        if (this.cgpa > 10.0)
            this.cgpa = 10.0;

        if (percentage >= 90)
            this.grade = "O (Outstanding)";
        else if (percentage >= 80)
            this.grade = "A+";
        else if (percentage >= 70)
            this.grade = "A";
        else if (percentage >= 60)
            this.grade = "B";
        else if (percentage >= 50)
            this.grade = "C";
        else
            this.grade = "F (Fail)";
    }
}

public class StudentResultSystem extends JFrame implements ActionListener {
    // GUI Components
    private JTextField txtRoll, txtName, txtSub1, txtSub2, txtSub3;
    private JButton btnAdd, btnSave, btnClear;
    private JTable table;
    private DefaultTableModel tableModel;

    // List to store all students for ranking
    private ArrayList<Student> studentList = new ArrayList<>();

    public StudentResultSystem() {
        setTitle("Student Result Processing System");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- TOP PANEL: Input Form ---
        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details & Marks (Out of 100)"));

        inputPanel.add(new JLabel("Roll Number:"));
        txtRoll = new JTextField();
        inputPanel.add(txtRoll);

        inputPanel.add(new JLabel("Student Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Subject 1 Marks:"));
        txtSub1 = new JTextField();
        inputPanel.add(txtSub1);

        inputPanel.add(new JLabel("Subject 2 Marks:"));
        txtSub2 = new JTextField();
        inputPanel.add(txtSub2);

        inputPanel.add(new JLabel("Subject 3 Marks:"));
        txtSub3 = new JTextField();
        inputPanel.add(txtSub3);

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout());
        btnAdd = new JButton("Calculate & Add Student");
        btnSave = new JButton("Save Report Cards to File");
        btnClear = new JButton("Clear Fields");

        btnAdd.addActionListener(this);
        btnSave.addActionListener(this);
        btnClear.addActionListener(this);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnSave);
        buttonPanel.add(btnClear);

        inputPanel.add(new JLabel("Actions:"));
        inputPanel.add(buttonPanel);

        add(inputPanel, BorderLayout.NORTH);

        // --- CENTER PANEL: Results Table ---
        String[] columns = { "Rank", "Roll No", "Name", "Sub 1", "Sub 2", "Sub 3", "Total", "CGPA", "Grade" };
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.CENTER);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnAdd) {
            addStudent();
        } else if (e.getSource() == btnSave) {
            saveToFile();
        } else if (e.getSource() == btnClear) {
            clearFields();
        }
    }

    private void addStudent() {
        try {
            String roll = txtRoll.getText().trim();
            String name = txtName.getText().trim();
            int s1 = Integer.parseInt(txtSub1.getText().trim());
            int s2 = Integer.parseInt(txtSub2.getText().trim());
            int s3 = Integer.parseInt(txtSub3.getText().trim());

            if (roll.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter both Roll Number and Name.", "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (s1 < 0 || s1 > 100 || s2 < 0 || s2 > 100 || s3 < 0 || s3 > 100) {
                JOptionPane.showMessageDialog(this, "Marks must be between 0 and 100.", "Input Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Add student and update ranks
            studentList.add(new Student(roll, name, s1, s2, s3));
            updateRanksAndTable();
            clearFields();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric marks.", "Format Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void updateRanksAndTable() {
        // Sort students in descending order of total marks
        studentList.sort((s1, s2) -> Integer.compare(s2.total, s1.total));

        // Clear existing table rows
        tableModel.setRowCount(0);

        // Assign ranks (handling ties) and populate table
        for (int i = 0; i < studentList.size(); i++) {
            Student s = studentList.get(i);
            if (i > 0 && s.total == studentList.get(i - 1).total) {
                s.rank = studentList.get(i - 1).rank;
            } else {
                s.rank = i + 1;
            }

            Object[] row = { s.rank, s.rollNo, s.name, s.sub1, s.sub2, s.sub3, s.total, s.cgpa, s.grade };
            tableModel.addRow(row);
        }
    }

    private void saveToFile() {
        if (studentList.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No student records to save!", "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Student_Report_Cards.txt"))) {
            writer.write("=========================================================================\n");
            writer.write("                        CLASS STUDENT REPORT CARDS                       \n");
            writer.write("=========================================================================\n\n");

            for (Student s : studentList) {
                writer.write("Rank       : " + s.rank + "\n");
                writer.write("Roll No    : " + s.rollNo + "\n");
                writer.write("Name       : " + s.name + "\n");
                writer.write("Marks      : Sub1 = " + s.sub1 + ", Sub2 = " + s.sub2 + ", Sub3 = " + s.sub3 + "\n");
                writer.write("Total Marks: " + s.total + " / 300\n");
                writer.write("CGPA       : " + s.cgpa + "\n");
                writer.write("Grade      : " + s.grade + "\n");
                writer.write("-------------------------------------------------------------------------\n");
            }

            JOptionPane.showMessageDialog(this, "Report cards successfully saved to 'Student_Report_Cards.txt'!",
                    "Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error saving file: " + ex.getMessage(), "File Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearFields() {
        txtRoll.setText("");
        txtName.setText("");
        txtSub1.setText("");
        txtSub2.setText("");
        txtSub3.setText("");
        txtRoll.requestFocus();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new StudentResultSystem().setVisible(true);
        });
    }
}