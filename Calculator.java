
package calculator;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Calculator extends JFrame { 

    JRadioButton cgpaRadio, sgpaRadio;
    JTextField currentCgpaField, numCoursesField;
    JButton enterBtn, calculateBtn, clearBtn, exitBtn;
    JTextField resultCgpaField, resultSgpaField;

    // NEW FIELDS FOR PERCENTAGE
    JTextField totalPercentageField, currentSemPercentageField;

    JPanel coursesPanel;
    JScrollPane scrollPane;

    ArrayList<JComboBox<String>> gradeBoxList = new ArrayList<>();
    ArrayList<JTextField> creditFields = new ArrayList<>();

    public Calculator() {

        setTitle("CGPA AND SGPA CALCULATOR");
        setSize(600, 780); // Increased height for new fields
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        // Title
        JLabel title = new JLabel("-: CGPA AND SGPA CALCULATOR :-");
        title.setFont(new Font("Serif", Font.BOLD, 26));
        title.setBounds(80, 10, 500, 40);
        add(title);

        // Radio Buttons
        cgpaRadio = new JRadioButton("CGPA");
        sgpaRadio = new JRadioButton("SGPA");

        ButtonGroup group = new ButtonGroup();
        group.add(cgpaRadio);
        group.add(sgpaRadio);

        cgpaRadio.setBounds(40, 70, 80, 30);
        sgpaRadio.setBounds(40, 150, 80, 30);

        add(cgpaRadio);
        add(sgpaRadio);

        // Current CGPA field
        JLabel currentCgpaLabel = new JLabel("Current CGPA:");
        currentCgpaLabel.setBounds(40, 110, 120, 25);
        add(currentCgpaLabel);

        currentCgpaField = new JTextField();
        currentCgpaField.setBounds(160, 110, 120, 25);
        add(currentCgpaField);

        // Number of courses
        JLabel numCoursesLabel = new JLabel("Number of Courses:");
        numCoursesLabel.setBounds(40, 190, 150, 25);
        add(numCoursesLabel);

        numCoursesField = new JTextField();
        numCoursesField.setBounds(180, 190, 80, 25);
        add(numCoursesField);

        enterBtn = new JButton("Enter");
        enterBtn.setBounds(280, 190, 80, 25);
        add(enterBtn);

        // Courses Panel inside ScrollPane
        coursesPanel = new JPanel();
        coursesPanel.setLayout(new GridLayout(0, 3, 10, 10));

        scrollPane = new JScrollPane(coursesPanel);
        scrollPane.setBounds(40, 240, 500, 200);
        add(scrollPane);

        // Headers
        JLabel gpHeader = new JLabel("Grade Point");
        gpHeader.setBounds(220, 220, 100, 20);
        add(gpHeader);

        JLabel crHeader = new JLabel("Credits");
        crHeader.setBounds(350, 220, 100, 20);
        add(crHeader);

        // Buttons
        calculateBtn = new JButton("Calculate");
        calculateBtn.setBounds(80, 460, 100, 30);

        clearBtn = new JButton("Clear");
        clearBtn.setBounds(240, 460, 100, 30);

        exitBtn = new JButton("Exit");
        exitBtn.setBounds(400, 460, 100, 30);

        add(calculateBtn);
        add(clearBtn);
        add(exitBtn);

        // Result fields
        JLabel cgpaLabel = new JLabel("CGPA:");
        cgpaLabel.setBounds(40, 530, 100, 25);
        add(cgpaLabel);

        resultCgpaField = new JTextField();
        resultCgpaField.setBounds(110, 530, 120, 25);
        add(resultCgpaField);

        JLabel sgpaLabel = new JLabel("SGPA:");
        sgpaLabel.setBounds(40, 580, 100, 25);
        add(sgpaLabel);

        resultSgpaField = new JTextField();
        resultSgpaField.setBounds(110, 580, 120, 25);
        add(resultSgpaField);

        // -------------------------------------------------------------
        // ⭐ NEW LABEL 1 → TOTAL PERCENTAGE (FROM CGPA)
        // -------------------------------------------------------------
        JLabel totalPercentageLabel = new JLabel("Total Percentage:");
        totalPercentageLabel.setBounds(40, 630, 150, 25);
        add(totalPercentageLabel);

        totalPercentageField = new JTextField();
        totalPercentageField.setBounds(180, 630, 120, 25);
        add(totalPercentageField);

        // -------------------------------------------------------------
        // ⭐ NEW LABEL 2 → CURRENT SEMESTER PERCENTAGE (FROM SGPA)
        // -------------------------------------------------------------
        JLabel currentSemPercentageLabel = new JLabel("Current Sem %:");
        currentSemPercentageLabel.setBounds(40, 670, 150, 25);
        add(currentSemPercentageLabel);

        currentSemPercentageField = new JTextField();
        currentSemPercentageField.setBounds(180, 670, 120, 25);
        add(currentSemPercentageField);

        // Button Actions
        enterBtn.addActionListener(e -> generateCourseFields());
        calculateBtn.addActionListener(e -> calculate());
        clearBtn.addActionListener(e -> clearAll());
        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    // Generate dynamic fields
    private void generateCourseFields() {
        String[] grades = {"O", "A+", "A", "B+", "B", "C+", "C"};

        coursesPanel.removeAll();
        gradeBoxList.clear();
        creditFields.clear();

        int n;
        try {
            n = Integer.parseInt(numCoursesField.getText());
            if (n <= 0) {
                JOptionPane.showMessageDialog(this, "Enter valid number of courses.");
                return;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number.");
            return;
        }

        for (int i = 1; i <= n; i++) {
            JLabel label = new JLabel("Course " + i);
            JComboBox<String> gradeBox = new JComboBox<>(grades);
            JTextField creditField = new JTextField();

            gradeBoxList.add(gradeBox);
            creditFields.add(creditField);

            coursesPanel.add(label);
            coursesPanel.add(gradeBox);
            coursesPanel.add(creditField);
        }

        coursesPanel.revalidate();
        coursesPanel.repaint();
    }

    // Grade to points
    private double convertGradeToPoints(String grade) {
        switch (grade) {
            case "O": return 10;
            case "A+": return 9;
            case "A": return 8;
            case "B+": return 7;
            case "B": return 6;
            case "C+": return 5;
            case "C": return 4;
        }
        return 0;
    }

    // Calculate SGPA and CGPA
    private void calculate() {

        // ⭐ ONLY ADDED VALIDATION (AS YOU ASKED)
        if (gradeBoxList.size() == 0) {
            JOptionPane.showMessageDialog(this,
                    "Please click ENTER and add course details before calculating.",
                    "Action Required",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        // Radio button validation
        if (!cgpaRadio.isSelected() && !sgpaRadio.isSelected()) {
            JOptionPane.showMessageDialog(this,
                    "Please select SGPA or CGPA before calculating.",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        double totalPoints = 0, totalCredits = 0;

        try {
            for (int i = 0; i < gradeBoxList.size(); i++) {

                String grade = (String) gradeBoxList.get(i).getSelectedItem();
                double gp = convertGradeToPoints(grade);

                double credit = Double.parseDouble(creditFields.get(i).getText());

                if (credit < 0 || credit > 4) {
                    JOptionPane.showMessageDialog(this,
                            "Invalid credit value for Course " + (i + 1) + ".\nCredits must be 0 to 4 only.");
                    return;
                }

                totalPoints += gp * credit;
                totalCredits += credit;
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Please enter valid numeric credits.");
            return;
        }

        double sgpa = totalPoints / totalCredits;
        resultSgpaField.setText(String.format("%.2f", sgpa));

        double finalCgpa = 0;

        // CGPA calculation if selected
        if (cgpaRadio.isSelected()) {
            try {
                double current = Double.parseDouble(currentCgpaField.getText());
                finalCgpa = (current + sgpa) / 2;
                resultCgpaField.setText(String.format("%.2f", finalCgpa));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Enter valid current CGPA.");
            }
        }

        // -------------------------------------------------------------
        // ⭐ NEW PERCENTAGE CALCULATIONS
        // -------------------------------------------------------------
        double baseCgpa = cgpaRadio.isSelected() ? finalCgpa : sgpa;

        double totalPercentage = baseCgpa * 9.5;
        double currentSemPercentage = sgpa * 9.5;

        totalPercentageField.setText(String.format("%.2f %%", totalPercentage));
        currentSemPercentageField.setText(String.format("%.2f %%", currentSemPercentage));
    }

    // CLEAR ALL
    private void clearAll() {
        currentCgpaField.setText("");
        numCoursesField.setText("");
        resultCgpaField.setText("");
        resultSgpaField.setText("");
        totalPercentageField.setText("");
        currentSemPercentageField.setText("");

        coursesPanel.removeAll();
        coursesPanel.repaint();
        gradeBoxList.clear();
        creditFields.clear();

        cgpaRadio.setSelected(false);
        sgpaRadio.setSelected(false);
    }

    public static void main(String[] args) {
        new Calculator();
    }
}
