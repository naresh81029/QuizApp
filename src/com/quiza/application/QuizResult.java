package com.quiza.application;

import java.util.List;

public class QuizResult {

    private int totalQuestions;
    private int correctAnswers;
    private int incorrectAnswers;
    private List<Boolean> questionCorrectness;
    private List<Integer> correctOptionIndexes;
    private List<Integer> userAnswers; // -1 => not answered in time or invalid

    public QuizResult(int totalQuestions,
                      int correctAnswers,
                      int incorrectAnswers,
                      List<Boolean> questionCorrectness,
                      List<Integer> correctOptionIndexes,
                      List<Integer> userAnswers) {

        this.totalQuestions = totalQuestions;
        this.correctAnswers = correctAnswers;
        this.incorrectAnswers = incorrectAnswers;
        this.questionCorrectness = questionCorrectness;
        this.correctOptionIndexes = correctOptionIndexes;
        this.userAnswers = userAnswers;
    }

    public void displayResult() {
        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions : " + totalQuestions);
        System.out.println("Correct Answers : " + correctAnswers);
        System.out.println("Incorrect Answers : " + incorrectAnswers);
        System.out.println("Score           : " + correctAnswers + " / " + totalQuestions);

        System.out.println("\n----- Question-wise Summary -----");
        for (int i = 0; i < totalQuestions; i++) {
            System.out.print("Q" + (i + 1) + ": ");

            if (userAnswers.get(i) == -1) {
                System.out.println("Not answered in time / Invalid input");
            } else {
                if (questionCorrectness.get(i)) {
                    System.out.print("Correct. ");
                } else {
                    System.out.print("Incorrect. ");
                }
                System.out.print("Your answer: Option " + userAnswers.get(i));
                System.out.print(" | Correct answer: Option " + (correctOptionIndexes.get(i) + 1));
                System.out.println();
            }
        }
        System.out.println("=================================\n");
    }

    // getters if needed
    public int getTotalQuestions() {
        return totalQuestions;
    }

    public int getCorrectAnswers() {
        return correctAnswers;
    }

    public int getIncorrectAnswers() {
        return incorrectAnswers;
    }
}

