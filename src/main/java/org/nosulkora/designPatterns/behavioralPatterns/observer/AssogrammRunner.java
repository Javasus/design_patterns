package org.nosulkora.designPatterns.behavioralPatterns.observer;

public class AssogrammRunner {
    public static void main(String[] args) {
        Assogramm assogramm = new Assogramm();

        assogramm.addPosts("Первая фотография от стримерши!");
        assogramm.addPosts("Вторая фотография от стримерши!");

        Observer firstSub = new Subscriber("Eugene");
        Observer secondSub = new Subscriber("Roman");

        assogramm.addObserver(firstSub);
        assogramm.addObserver(secondSub);

        assogramm.addPosts("Третья фотография от стримерши с едой");

        assogramm.removeObserver(firstSub);

        assogramm.removePosts("Первая фотография от стримерши!");

    }
}
