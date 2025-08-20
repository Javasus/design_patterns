package org.nosulkora.designPatterns.behavioralPatterns.templateMethod;

public abstract class ExerciseTemplate {
    public void exercise() {
        System.out.println("Разминка");
        showExercise();
        System.out.println("Отдых");
    }

    public abstract void showExercise();
}
