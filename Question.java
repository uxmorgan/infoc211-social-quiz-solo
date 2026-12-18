/* Project: Social Style Quiz
 * Project owner: Morgan C. Smith
 * Date: December 18, 2026
 * Description: Stores a quiz question and its two choices.
 */

public class Question {
    private String prompt;
    private String[] choices;

    // Creates a question from a prompt and two choices.
    public Question(String prompt, String[] choices) {
        setPrompt(prompt);
        setChoices(choices);
    }

    // Returns the question text.
    public String getPrompt() {
        return prompt;
    }

    // Sets the question text to prompt.
    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    // Returns a copy of the answer choices.
    public String[] getChoices() {
        return choices.clone();
    }

    // Sets the answer choices using an array of two strings.
    public void setChoices(String[] choices) {
        if (choices == null || choices.length != 2) {
            throw new IllegalArgumentException("Exactly two choices are required.");
        }
        this.choices = choices.clone();
    }
}
