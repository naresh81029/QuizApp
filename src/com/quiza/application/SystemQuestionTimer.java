package com.quiza.application;

public class SystemQuestionTimer implements QuestionTimer {

    @Override
    public long startTimer() {
        // returns current time in milliseconds
        return System.currentTimeMillis();
    }

    @Override
    public boolean isTimeUp(long startTimeMillis, long answerTimeMillis, int timeLimitSeconds) {
        long elapsedMillis = answerTimeMillis - startTimeMillis;
        long limitMillis = timeLimitSeconds * 1000L;
        return elapsedMillis > limitMillis;
    }
}

