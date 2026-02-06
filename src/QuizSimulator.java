import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class QuizSimulator extends JFrame {

    String[] questions = {
            "Java is a ____ language?",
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

    JLabel lblQuestion;
    JRadioButton opt1, opt2, opt3, opt4;
    ButtonGroup bg;
    JButton btnNext;
    JTextArea txtResult;
    JTextField txtName;

    public QuizSimulator() {
        setTitle("Smart Exam System");
        setSize(500, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new GridLayout(2, 1));
        top.add(new JLabel("Enter Name:"));
        txtName = new JTextField();
        top.add(txtName);
        add(top, BorderLayout.NORTH);

        JPanel center = new JPanel(new GridLayout(6, 1));
        lblQuestion = new JLabel();
        center.add(lblQuestion);

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        bg = new ButtonGroup();
        bg.add(opt1);
        bg.add(opt2);
        bg.add(opt3);
        bg.add(opt4);

        center.add(opt1);
        center.add(opt2);
        center.add(opt3);
        center.add(opt4);

        add(center, BorderLayout.CENTER);

        JPanel bottom = new JPanel();
        btnNext = new JButton("Next");
        bottom.add(btnNext);
        add(bottom, BorderLayout.SOUTH);

        txtResult = new JTextArea(5, 30);
        txtResult.setEditable(false);
        add(new JScrollPane(txtResult), BorderLayout.EAST);

        loadQuestion();

        btnNext.addActionListener(e -> nextQuestion());
    }

    void loadQuestion() {
        lblQuestion.setText("Q" + (index + 1) + ": " + questions[index]);
        opt1.setText(options[index][0]);
        opt2.setText(options[index][1]);
        opt3.setText(options[index][2]);
        opt4.setText(options[index][3]);
        bg.clearSelection();
    }

    int getAnswer() {
        if (opt1.isSelected()) return 1;
        if (opt2.isSelected()) return 2;
        if (opt3.isSelected()) return 3;
        if (opt4.isSelected()) return 4;
        return 0;
    }

    void nextQuestion() {
        if (txtName.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter your name!");
            return;
        }

        int choice = getAnswer();
        if (choice == 0) {
            JOptionPane.showMessageDialog(this, "Select an option!");
            return;
        }

        if (choice == answers[index]) score++;

        index++;

        if (index < questions.length) {
            loadQuestion();
        } else {
            showResult();
        }
    }

    void showResult() {
        double percentage = (score * 100.0) / questions.length;
        char grade;

        if (percentage >= 85) grade = 'A';
        else if (percentage >= 75) grade = 'B';
        else if (percentage >= 65) grade = 'C';
        else if (percentage >= 50) grade = 'D';
        else grade = 'F';

        txtResult.setText(
                "Name: " + txtName.getText() +
                        "\nScore: " + score + "/" + questions.length +
                        "\nPercentage: " + percentage +
                        "\nGrade: " + grade
        );

        saveResult(txtName.getText(), score, grade);
        btnNext.setEnabled(false);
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
        SwingUtilities.invokeLater(() -> new QuizSimulator().setVisible(true));
    }
}