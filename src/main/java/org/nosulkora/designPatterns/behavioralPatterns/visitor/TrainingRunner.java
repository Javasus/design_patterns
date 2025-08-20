package org.nosulkora.designPatterns.behavioralPatterns.visitor;

public class TrainingRunner {
    public static void main(String... args){
        Training training = new Training();

        Athlete beginner = new BeginnerAthlete();
        Athlete profi = new ProfessionalAthlete();

        System.out.println("Beginner in action: ");
        training.beExercise(beginner);

        System.out.println("\n=============================\n");

        System.out.println("Professional in action: ");
        training.beExercise(profi);

    }
}
