package org.nosulkora.designPatterns.behavioralPatterns.visitor;

public class Stretching implements TrainingElement {
    @Override
    public void beExercise(Athlete athlete) {
        athlete.doIt(this);
    }
}
