/* Project: Social Style Quiz
 * Project owner: Morgan C. Smith
 * Date: December 18, 2026
 * Description: Displays the quiz and handles the user's answers.
 */

import javax.swing.*;
import java.awt.Font;

public class QuizApp extends JFrame {
    private final Quiz quiz = new Quiz();
    private final JLabel progress = new JLabel();
    private final JLabel prompt = new JLabel();
    private final JRadioButton first = new JRadioButton();
    private final JRadioButton second = new JRadioButton();
    private final ButtonGroup group = new ButtonGroup();
    private final JButton next = new JButton("Next");

    // Creates the quiz window and displays the first question.
    public QuizApp() {
        super("Social Style Quiz");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(620, 360);
        setLocationRelativeTo(null);
        setContentPane(createPanel());
        next.addActionListener(e -> advance());
        showQuestion();
    }

    // Returns a panel containing the labels, answer choices and button.
    private JPanel createPanel() {
        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(24, 32, 24, 32));
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel title = new JLabel("Discover your social style");
        title.setFont(new Font("SansSerif", Font.BOLD, 25));
        panel.add(title);
        panel.add(Box.createVerticalStrut(16));
        panel.add(progress);
        panel.add(Box.createVerticalStrut(16));
        panel.add(prompt);
        group.add(first);
        group.add(second);
        panel.add(first);
        panel.add(second);
        panel.add(Box.createVerticalGlue());
        panel.add(next);
        return panel;
    }

    // Displays the current question and clears the previous selection.
    private void showQuestion() {
        progress.setText("Question " + (quiz.getCurrent() + 1) + " of " + quiz.getTotal());
        Question question = quiz.getCurrentQuestion();
        prompt.setText(question.getPrompt());
        first.setText(question.getChoices()[0]);
        second.setText(question.getChoices()[1]);
        first.setVisible(true);
        second.setVisible(true);
        group.clearSelection();
        if (quiz.getCurrent() == quiz.getTotal() - 1) {
            next.setText("See result");
        } else {
            next.setText("Next");
        }
    }

    // Records a selected answer or restarts a completed quiz.
    private void advance() {
        if (quiz.isFinished()) {
            quiz.reset();
            showQuestion();
            return;
        }
        if (!first.isSelected() && !second.isSelected()) {
            JOptionPane.showMessageDialog(this, "Please select an answer.");
            return;
        }
        quiz.answer(second.isSelected() ? 1 : 0);
        if (quiz.isFinished()) {
            showResult();
        } else {
            showQuestion();
        }
    }

    // Returns a short description of the given personality type.
    private String getDescription(String result) {
        if (result.equals("Introvert")) {
            return "You tend to recharge through quiet time.";
        } else if (result.equals("Extrovert")) {
            return "You tend to recharge through social activity.";
        }
        return "You tend to enjoy a balance of both.";
    }

    // Displays the personality type and the option to retake the quiz.
    private void showResult() {
        String result = quiz.getResult();
        progress.setText("Quiz complete");
        prompt.setText("<html><h2>" + result + "</h2>" + getDescription(result)
            + "<br><br>Social score: " + quiz.getScore() + " / " + quiz.getTotal()
            + "<br>For entertainment only.</html>");
        first.setVisible(false);
        second.setVisible(false);
        next.setText("Retake quiz");
    }

    // Starts the program; command-line arguments are not used.
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new QuizApp().setVisible(true));
    }
}
