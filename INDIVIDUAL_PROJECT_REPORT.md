# Social Style Quiz – Individual Project Report

**Name:** Morgan C. Smith  
**Course:** INFO-C211 – Programming II  
**Project:** Social Style Quiz  
**Date:** December 18, 2026

## Project Overview

The Social Style Quiz is an interactive Java application that determines a user's social style based on their responses to six multiple-choice questions. The purpose of this project is to demonstrate object-oriented programming, data structures, graphical user interfaces, and program testing.

The application categorizes users as introverts, extroverts, or ambiverts based on their final score.

## Program Structure

The project consists of four Java classes:

- **Question.java:** Stores individual questions and their corresponding answer choices using a String array.
- **Quiz.java:** Uses an ArrayList to store questions, keep track of the user's score, and determine the final result.
- **QuizApp.java:** Uses Java Swing to create the graphical user interface and manage user interactions.
- **QuizTest.java:** Tests the scoring system, reset functionality, and handling of invalid answers.

## Application Functionality

The application displays one question at a time and allows the user to select between two answers. Each answer contributes either zero or one point toward the final score. Once all six questions have been answered, the application displays the user's personality type and provides the option to retake the quiz.

## Individual Contribution

This project was organized as an individual project rather than a group project. My assigned responsibilities covered the question structure, scoring system, graphical interface, program testing, and project documentation. Agent assistance was used to upload the completed project into GitHub.

## Testing

The testing class checks all seven possible numerical scores to ensure that the application returns the appropriate personality type. It also checks that invalid answers are rejected and that restarting the quiz correctly resets the score and question number.

## Conclusion

The Social Style Quiz demonstrates how multiple Java classes can work together to create an interactive application. It incorporates arrays, ArrayLists, constructors, methods, conditional statements, and graphical user interface components into a functional program.

## GitHub Repository

[https://github.com/uxmorgan/infoc211-social-quiz-solo](https://github.com/uxmorgan/infoc211-social-quiz-solo)
