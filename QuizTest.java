/* Project: Social Style Quiz
 * Project owner: Morgan C. Smith
 * Date: December 18, 2026
 * Description: Tests the quiz scores and reset behavior.
 */

public class QuizTest {
    // Throws an error with message if condition is false.
    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    // Checks the result for each possible score from zero to six.
    private static void testScores() {
        String[] expected = {"Introvert", "Introvert", "Introvert", "Ambivert",
            "Extrovert", "Extrovert", "Extrovert"};
        Quiz quiz = new Quiz();

        for (int score = 0; score <= 6; score++) {
            quiz.reset();
            for (int i = 0; i < 6; i++) {
                quiz.answer(i < score ? 1 : 0);
            }
            check(quiz.isFinished(), "Quiz did not finish.");
            check(quiz.getScore() == score, "Incorrect score.");
            check(quiz.getResult().equals(expected[score]), "Incorrect result.");
        }
    }

    // Checks that restarting clears both the score and question number.
    private static void testReset() {
        Quiz quiz = new Quiz();
        quiz.answer(1);
        quiz.reset();
        check(quiz.getScore() == 0, "Score did not reset.");
        check(quiz.getCurrent() == 0, "Question number did not reset.");
    }

    // Checks that invalid answers do not change the quiz progress.
    private static void testInvalidAnswer() {
        Quiz quiz = new Quiz();
        boolean rejected = false;
        try {
            quiz.answer(2);
        } catch (IllegalArgumentException e) {
            rejected = true;
        }
        check(rejected, "Invalid answer accepted.");
        check(quiz.getCurrent() == 0, "Question number changed.");
    }

    // Runs the tests; command-line arguments are not used.
    public static void main(String[] args) {
        testScores();
        testReset();
        testInvalidAnswer();
        System.out.println("All quiz tests passed.");
    }
}
