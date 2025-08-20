package org.nosulkora.designPatterns.behavioralPatterns.visitor;

public interface Athlete {
    public void doIt(WarmUp warmUp);
    public void doIt(TrainingClass trainingClass);
    public void doIt(Stretching stretching);
}
