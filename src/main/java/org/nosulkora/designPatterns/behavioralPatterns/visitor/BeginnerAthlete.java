package org.nosulkora.designPatterns.behavioralPatterns.visitor;

public class BeginnerAthlete implements  Athlete {
    @Override
    public void doIt(TrainingClass trainingClass) {
        System.out.println("Выполнение упражнения с ошибками");
    }

    @Override
    public void doIt(WarmUp warmUp) {
        System.out.println("Плохая разминка");
    }

    @Override
    public void doIt(Stretching stretching) {
        System.out.println("Плохая растяжка после тренировки");
    }
}
