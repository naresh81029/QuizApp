package com.quiza.application;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class QuizApplication {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1. Create questions
        List<Question> questions = new ArrayList<>();

        questions.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"this", "super", "extends", "implements"},
                2 // "extends" (0-based index)
        ));

        questions.add(new Question(
                "Which of the following is not a Java primitive type?",
                new String[]{"int", "String", "double", "boolean"},
                1 // "String"
        ));

        questions.add(new Question(
                "What is the size of an int in Java?",
                new String[]{"4 bytes", "2 bytes", "8 bytes", "Depends on OS"},
                0 // "4 bytes"
        ));

        questions.add(new Question(
                "Which collection class stores unique elements only?",
                new String[]{"ArrayList", "LinkedList", "HashSet", "Vector"},
                2 // "HashSet"
        ));

        // 2. Create timer implementation
        QuestionTimer timer = new SystemQuestionTimer();

        // 3. Time limit per question (in seconds)
        int timeLimitSeconds = 10;

        // 4. Create quiz object
        Quiz quiz = new Quiz(questions, timer, timeLimitSeconds, scanner);

        // 5. Start quiz and get result
        QuizResult result = quiz.startQuiz();

        // 6. Display final result screen
        result.displayResult();

        scanner.close();
    }
}

