package org.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;

public class StudentWithClock implements Learner{
    private final Learner learner;
    public StudentWithClock(Learner learner){
        this.learner = learner;
    }
    @Override
    public void learn() {
        learner.learn();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("hh:mm:ss");
        System.out.printf("Текущее время: %s", LocalDateTime.now().format(formatter));
    }
}
