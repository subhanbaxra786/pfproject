import javax.swing.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExamSimulator extends JFrame {

    String[] questions = {
            "Java is a_____language?",
            "Which keyword is used to create an object?",
            "Which data type stores true/false?",
            "Which symbol is used for comments?"
    };

    String[][] options = {
            {"Low Level", "High Level", "Machine", "Assembly"},
            {"new", "create", "object", "class"},
            {"int", "float", "boolean", "double"},
            {"//", "##", "**", "%%"}
    };

    int[] answers = {2, 1, 3, 1};

    int index = 0;
    int score = 0;

    JLabel lblTitle = new JLabel("SMART EXAM & QUIZ SIMULATOR");
    JLabel lblQuestion = new JLabel();
    JLabel lblResult = new JLabel();
    JLabel lblPercentage = new JLabel();

    JTextField txtName = new JTextField();

    JRadioButton opt1 = new JRadioButton();
    JRadioButton opt2 = new JRadioButton();
    JRadioButton opt3 = new JRadioButton();
    JRadioButton opt4 = new JRadioButton();

    ButtonGroup group = new ButtonGroup();

    JButton btnNext = new JButton("Next");
    JButton btnSubmit = new JButton("Submit");
    JButton btnExit = new JButton("Exit");

    public ExamSimulator() {

        setTitle("Smart Quiz");
        setSize(550, 420);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        lblTitle.setBounds(140, 10, 300, 30);
        add(lblTitle);

        JLabel nameLabel = new JLabel("Student Name:");
        nameLabel.setBounds(30, 50, 100, 25);
        add(nameLabel);

        txtName.setBounds(140, 50, 160, 25);
        add(txtName);

        lblQuestion.setBounds(30, 90, 480, 30);
        add(lblQuestion);

        opt1.setBounds(30, 130, 200, 25);
        opt2.setBounds(30, 160, 200, 25);
        opt3.setBounds(30, 190, 200, 25);
        opt4.setBounds(30, 220, 200, 25);

        add(opt1);
        add(opt2);
        add(opt3);
        add(opt4);

        group.add(opt1);
        group.add(opt2);
        group.add(opt3);
        group.add(opt4);

        btnNext.setBounds(280, 130, 100, 30);
        btnSubmit.setBounds(280, 170, 100, 30);
        btnExit.setBounds(280, 210, 100, 30);

        add(btnNext);
        add(btnSubmit);
        add(btnExit);

        lblResult.setBounds(30, 270, 480, 25);
        lblPercentage.setBounds(30, 300, 480, 25);

        add(lblResult);
        add(lblPercentage);

        loadQuestion();

        btnNext.addActionListener(e -> nextQuestion());
        btnSubmit.addActionListener(e -> showResult());
        btnExit.addActionListener(e -> System.exit(0)); // Exit button closes the program
    }

    void loadQuestion() {
        lblQuestion.setText(questions[index]);
        opt1.setText(options[index][0]);
        opt2.setText(options[index][1]);
        opt3.setText(options[index][2]);
        opt4.setText(options[index][3]);
        group.clearSelection();
    }

    void nextQuestion() {

        // Check if student name is entered before moving to next question
        if (txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name before continuing!");
            return;
        }

        int selected = getSelected();

        if (selected == 0) {
            JOptionPane.showMessageDialog(this, "Select an option first!");
            return;
        }

        if (selected == answers[index]) {
            score++;
        }

        index++;

        if (index < questions.length) {
            loadQuestion();
        } else {
            JOptionPane.showMessageDialog(this, "You have reached the last question. Click Submit to finish exam.");
        }
    }

    void showResult() {

        if (txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name first!");
            return;
        }

        double percent = (score * 100.0) / questions.length;
        char grade;

        if (percent >= 85) grade = 'A';
        else if (percent >= 75) grade = 'B';
        else if (percent >= 65) grade = 'C';
        else if (percent >= 50) grade = 'D';
        else grade = 'F';

        lblResult.setText("Name: " + txtName.getText() + "    Score: " + score);
        lblPercentage.setText("Percentage: " + percent + "%    Grade: " + grade);

        saveResult(txtName.getText(), score, grade);
    }

    int getSelected() {
        if (opt1.isSelected()) return 1;
        if (opt2.isSelected()) return 2;
        if (opt3.isSelected()) return 3;
        if (opt4.isSelected()) return 4;
        return 0;
    }

    void saveResult(String name, int score, char grade) {

        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter("results.txt", true));
            String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
            bw.write(name + "," + score + "," + grade + "," + date);
            bw.newLine();
            bw.close();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error saving result!");
        }
    }

    public static void main(String[] args) {
        new ExamSimulator().setVisible(true);
    }
}
