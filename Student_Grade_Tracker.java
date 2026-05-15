import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Student_Grade_Tracker extends JFrame {

    private JTextField inputField;
    private JTextArea displayArea;
    private JButton addButton, calculateButton;

    private ArrayList<Integer> grades = new ArrayList<>();

    public Student_Grade_Tracker() {
        setTitle("Student Grade Tracker");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel (Input)
        JPanel topPanel = new JPanel();
        inputField = new JTextField(10);
        addButton = new JButton("Add Grade");

        topPanel.add(new JLabel("Enter Grade: "));
        topPanel.add(inputField);
        topPanel.add(addButton);

        add(topPanel, BorderLayout.NORTH);

        // Center Area (Display)
        displayArea = new JTextArea();
        displayArea.setEditable(false);
        add(new JScrollPane(displayArea), BorderLayout.CENTER);

        // Bottom Panel (Calculate)
        JPanel bottomPanel = new JPanel();
        calculateButton = new JButton("Calculate Report");
        bottomPanel.add(calculateButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Button Actions
        addButton.addActionListener(e -> addGrade());
        calculateButton.addActionListener(e -> calculateReport());

        setVisible(true);
    }

    // Add Grade
    private void addGrade() {
        try {
            int grade = Integer.parseInt(inputField.getText());
            grades.add(grade);
            displayArea.append("Added Grade: " + grade + "\n");
            inputField.setText("");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number!");
        }
    }

    // Calculate Report
    private void calculateReport() {
        if (grades.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No grades entered!");
            return;
        }

        int highest = grades.get(0);
        int lowest = grades.get(0);
        int sum = 0;

        for (int g : grades) {
            if (g > highest) highest = g;
            if (g < lowest) lowest = g;
            sum += g;
        }

        double average = (double) sum / grades.size();

        displayArea.append("\n--- Report ---\n");
        displayArea.append("Grades: " + grades + "\n");
        displayArea.append("Highest: " + highest + "\n");
        displayArea.append("Lowest: " + lowest + "\n");
        displayArea.append("Average: " + average + "\n\n");
    }

    public static void main(String[] args) {
        new Student_Grade_Tracker();
    }
}