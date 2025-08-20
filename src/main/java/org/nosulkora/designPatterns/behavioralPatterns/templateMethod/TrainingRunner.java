package org.nosulkora.designPatterns.behavioralPatterns.templateMethod;

public class TrainingRunner {
    public static void main(String[] args) {
        ExerciseTemplate pullUps = new PullUps();
        ExerciseTemplate pushUps = new PushUps();

        pushUps.exercise();
        System.out.println("\n======================\n");
        pullUps.exercise();
    }


}
