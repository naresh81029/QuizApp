package com.quiza.application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Quiz implements QuizOperations {

    private List<Question> questions;
    private QuestionTimer timer;
    private int timeLimitSeconds;
    private Scanner scanner;

    public Quiz(List<Question> questions, QuestionTimer timer, int timeLimitSeconds, Scanner scanner) {
        this.questions = questions;
        this.timer = timer;
        this.timeLimitSeconds = timeLimitSeconds;
        this.scanner = scanner;
    }

    @Override
    public QuizResult startQuiz() {
        int totalQuestions = questions.size();
        int correctCount = 0;
        int incorrectCount = 0;

        List<Boolean> correctnessList = new ArrayList<>();
        List<Integer> correctOptionIndexes = new ArrayList<>();
        List<Integer> userAnswers = new ArrayList<>(); // store user choice (1-based), -1 if not answered

        System.out.println("\n===== QUIZ STARTED =====");
        System.out.println("You have " + timeLimitSeconds + " seconds for each question.");
        System.out.println("Enter the option number (1, 2, 3, ...).");
        System.out.println("=========================\n");

        // clear initial leftover newline if any
        scanner.nextLine();

        for (int i = 0; i < totalQuestions; i++) {
            Question q = questions.get(i);
            System.out.println("Question " + (i + 1) + ": " + q.getQuestionText());

            String[] options = q.getOptions();
            for (int j = 0; j < options.length; j++) {
                System.out.println((j + 1) + ". " + options[j]);
            }

            System.out.println("You have " + timeLimitSeconds + " seconds. Enter your answer:");

            long startTime = timer.startTimer();

            String input = scanner.nextLine();
            long answerTime = System.currentTimeMillis();

            boolean timeUp = timer.isTimeUp(startTime, answerTime, timeLimitSeconds);

            if (timeUp) {
                System.out.println("⏰ Time is up! This question will be marked as incorrect.\n");
                incorrectCount++;
                correctnessList.add(false);
                correctOptionIndexes.add(q.getCorrectOptionIndex());
                userAnswers.add(-1);
                continue;
            }

            int userChoice;
            try {
                userChoice = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. This question will be marked as incorrect.\n");
                incorrectCount++;
                correctnessList.add(false);
                correctOptionIndexes.add(q.getCorrectOptionIndex());
                userAnswers.add(-1);
                continue;
            }

            if (userChoice < 1 || userChoice > options.length) {
                System.out.println("Option out of range. This question will be marked as incorrect.\n");
                incorrectCount++;
                correctnessList.add(false);
                correctOptionIndexes.add(q.getCorrectOptionIndex());
                userAnswers.add(userChoice);
                continue;
            }

            int chosenIndex = userChoice - 1;
            boolean isCorrect = (chosenIndex == q.getCorrectOptionIndex());

            if (isCorrect) {
                System.out.println("✅ Correct!\n");
                correctCount++;
            } else {
                System.out.println("❌ Incorrect.\n");
                incorrectCount++;
            }

            correctnessList.add(isCorrect);
            correctOptionIndexes.add(q.getCorrectOptionIndex());
            userAnswers.add(userChoice);
        }

        return new QuizResult(
                totalQuestions,
                correctCount,
                incorrectCount,
                correctnessList,
                correctOptionIndexes,
                userAnswers
        );
    }
}

