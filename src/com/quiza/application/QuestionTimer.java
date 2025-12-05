package com.quiza.application;

public interface QuestionTimer {
    long startTimer();
    boolean isTimeUp(long startTimeMillis, long answerTimeMillis, int timeLimitSeconds);
}

