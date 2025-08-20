package org.nosulkora.designPatterns.behavioralPatterns.visitor;

public class ProfessionalAthlete implements Athlete {
    @Override
    public void doIt(TrainingClass trainingClass) {
        System.out.println("Правильное и эфективное выполнение упражнений");
    }

    @Override
    public void doIt(WarmUp warmUp) {
        System.out.println("Хорошая длительная разминка");
    }

    @Override
    public void doIt(Stretching stretching) {
        System.out.println("Качественная растяжка после тренировки");
    }
}
