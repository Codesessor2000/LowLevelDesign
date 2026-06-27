package org.example.DesignPatterns.BehaviouralDesignPatterns.ObserverDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class DemoObserver {
    static void main() {
        YOUTUBEChannel channel = new YOUTUBEChannel();
        Subscriber chaitanya = new EmailSubscriber("chaitanya");
        Subscriber samruddhi = new YoutubeSUbscriber("samruddhi");
        Subscriber utkarsha =  new YoutubeSUbscriber("utkarsha");

        channel.addSubscriber(chaitanya);
        channel.addSubscriber(samruddhi);
        channel.addSubscriber(utkarsha);
        System.out.println("===========================");

        channel.removeSubscriber(chaitanya);
        System.out.println("===========================");
        channel.uploadVideo("new Video");
    }
}

interface Subscriber{
    void update(String video);
}
class YoutubeSUbscriber  implements Subscriber{
    public String name;
    public String getName() {
        return name;
    }
    public YoutubeSUbscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String video) {
        System.out.println(name + " received video " + video + " on youtube");
    }
}

class EmailSubscriber  implements Subscriber{
    public String name;
    public EmailSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String video) {
        System.out.println(name + " received video " + video + " on email");
    }
}

interface Channel{
    void addSubscriber(Subscriber subscriber);
    void removeSubscriber(Subscriber subscriber);
    void notifySubscribers(String video);
    void uploadVideo(String video);
}

class YOUTUBEChannel implements Channel{
    List<String> uploadedVideos = new ArrayList<>();
    List<Subscriber> subscribers = new ArrayList<Subscriber>();
    @Override
    public void addSubscriber(Subscriber subscriber) {
        subscribers.add(subscriber);
        System.out.println(subscriber.getClass().getSimpleName() + " added as subscriber");
    }
    @Override
    public void removeSubscriber(Subscriber subscriber) {
        subscribers.remove(subscriber);
        System.out.println(subscriber.getClass().getSimpleName() + " removed");
    }
    @Override
    public void notifySubscribers(String video) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update(video);
        }
    }
    @Override
    public void uploadVideo(String video) {
        uploadedVideos.add(video);
        System.out.println("added video: "+video + " on youtube");
        notifySubscribers(video);
    }
}
