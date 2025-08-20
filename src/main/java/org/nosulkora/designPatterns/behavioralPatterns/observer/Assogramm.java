package org.nosulkora.designPatterns.behavioralPatterns.observer;

import java.util.ArrayList;
import java.util.List;

public class Assogramm implements Observed{
    List<String> posts = new ArrayList<>();
    List<Observer> subscribers = new ArrayList<>();

    public void addPosts(String post) {
        this.posts.add(post);
        notifyObservers();
    }

    public void removePosts(String post) {
        this.posts.remove(post);
        notifyObservers();
    }

    @Override
    public void addObserver(Observer observer) {
        this.subscribers.add(observer);
    }

    @Override
    public void removeObserver(Observer observer) {
        this.subscribers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer sub : subscribers) {
            sub.handleEvent(this.posts);
        }
    }
}
