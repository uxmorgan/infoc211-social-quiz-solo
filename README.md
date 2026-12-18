# Social Style Quiz

## Project Description

Social Style Quiz is a Java program that asks six questions about everyday social preferences. Based on the user's answers, the program determines whether the user is an introvert, extrovert, or ambivert.

## Project Owner and Class Distribution

**Morgan C. Smith**

This is an individual project.

| Source File | Description |
|---|---|
| Question.java | Stores the question text and answer choices. |
| Quiz.java | Stores the questions, tracks the score, and determines the result. |
| QuizApp.java | Creates the graphical user interface and handles user interaction. |
| QuizTest.java | Tests the scoring system, reset functionality, and invalid answers. |

## Program Functionality

The program uses an ArrayList to store the questions and a String array to store the answer choices for each question.

The first answer choice adds zero points, and the second answer choice adds one point.

- 0–2 points: Introvert
- 3 points: Ambivert
- 4–6 points: Extrovert

The interface displays one question at a time. The user selects an answer and clicks Next to continue. After answering all six questions, the user receives a result and has the option to retake the quiz.

## Running the Program

A Java Development Kit (JDK 8 or newer) is required.

Compile the Java files:

```
javac Question.java Quiz.java QuizApp.java QuizTest.java
```

Run the application:

```
java QuizApp
```

## Testing

Run the following command to test the program:

```
java QuizTest
```

The tests check the possible quiz results, reset functionality, and invalid answer handling.

## Screenshots

- Question screen: `media/01-question.png`
- Result screen: `media/02-result.png`

## Resources

The program uses Java's built-in Swing, AWT, ArrayList, and array features. No external graphics, sounds, or libraries are required.

Documentation assistance: ChatGPT.
