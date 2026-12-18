/* Project: Social Style Quiz
 * Project owner: Morgan C. Smith
 * Date: December 18, 2026
 * Description: Stores the questions and calculates the result.
 */

import java.util.ArrayList;

public class Quiz {
    private ArrayList<Question> questions;
    private int current;
    private int score;

    // Creates the quiz with six questions and a score of zero.
    public Quiz() {
        questions = new ArrayList<>();
        questions.add(new Question("How do you recharge after a long week?",
            new String[] {"Quiet time alone", "Going out with friends"}));
        questions.add(new Question("At a party, what feels most natural?",
            new String[] {"Talking with one or two people", "Meeting lots of new people"}));
        questions.add(new Question("How do you usually process ideas?",
            new String[] {"Think privately first", "Talk them through with others"}));
        questions.add(new Question("What is your ideal weekend?",
            new String[] {"A peaceful day at home", "A day full of social plans"}));
        questions.add(new Question("How do you feel after a group activity?",
            new String[] {"Ready for some quiet time", "Energized and ready for more"}));
        questions.add(new Question("Which work setting do you prefer?",
            new String[] {"Independent work", "Collaborative group work"}));
        reset();
    }

    // Returns the current question before the quiz is finished.
    public Question getCurrentQuestion() {
        return questions.get(current);
    }

    // Returns the number of questions answered.
    public int getCurrent() {
        return current;
    }

    // Returns the total number of questions.
    public int getTotal() {
        return questions.size();
    }

    // Returns the current score.
    public int getScore() {
        return score;
    }

    // Adds choice (0 or 1) to the score and advances to the next question.
    public void answer(int choice) {
        if (isFinished()) {
            throw new IllegalStateException("Quiz is finished.");
        }
        if (choice < 0 || choice > 1) {
            throw new IllegalArgumentException("Choose 0 or 1.");
        }
        score += choice;
        current++;
    }

    // Returns true when all questions have been answered.
    public boolean isFinished() {
        return current == questions.size();
    }

    // Returns the personality type after all questions have been answered.
    public String getResult() {
        if (!isFinished()) {
            throw new IllegalStateException("Finish the quiz first.");
        }
        if (score <= 2) {
            return "Introvert";
        } else if (score >= 4) {
            return "Extrovert";
        }
        return "Ambivert";
    }

    // Resets the score and question number to zero.
    public void reset() {
        current = 0;
        score = 0;
    }
}
