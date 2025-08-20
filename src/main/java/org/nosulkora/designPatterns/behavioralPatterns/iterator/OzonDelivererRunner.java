package org.nosulkora.designPatterns.behavioralPatterns.iterator;

import org.nosulkora.designPatterns.structuralPatterns.flyweight.Deliverer;

public class OzonDelivererRunner {
    public static void main(String[] args) {
        String[] skills = {"Sociability", "scooter control", "bicycle control", "punctuality", "endurance"};

        OzonDeliverer ozonDeliverer = new OzonDeliverer("Roman Nosulko", skills);

        Iterator iterator = ozonDeliverer.getIterator();

        System.out.println("Deliverer: " + ozonDeliverer.getName());
        System.out.println("Skills: ");
        while (iterator.hasNext()) {
            System.out.print(iterator.next().toString() + " ");
        }
    }
}
