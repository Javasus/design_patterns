package org.nosulkora.designPatterns.behavioralPatterns.visitor;

public class WarmUp implements TrainingElement {
    @Override
    public void beExercise(Athlete athlete) {
        athlete.doIt(this);
    }
}
