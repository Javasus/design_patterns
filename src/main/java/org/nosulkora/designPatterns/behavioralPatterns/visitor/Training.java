package org.nosulkora.designPatterns.behavioralPatterns.visitor;

public class Training implements TrainingElement{
    TrainingElement[] trainingElements;

    public Training() {
        this.trainingElements = new TrainingElement[] {
                new WarmUp(),
                new TrainingClass(),
                new Stretching()
        };
    }

    @Override
    public void beExercise(Athlete athlete) {
        for (TrainingElement element : trainingElements) {
            element.beExercise(athlete);
        }
    }
}
