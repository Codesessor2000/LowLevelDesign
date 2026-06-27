package org.example.DesignPatterns.BehaviouralDesignPatterns.ObserverDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class TraditionalObserver {
    static void main() {
        YoutubeChannel youtubeChannel = new YoutubeChannel();
        YoutubeSubscriber chaitanya = new YoutubeSubscriber("chaitanya");
        YoutubeSubscriber samruddhi = new YoutubeSubscriber("samruddhi");

        System.out.println("======");
        youtubeChannel.addSubscriber(chaitanya);
        youtubeChannel.addSubscriber(samruddhi);

        youtubeChannel.uploadVideo("https://www.youtube.com");
        System.out.println("======");
        chaitanya.watchVideo(youtubeChannel);
        System.out.println("======");
        samruddhi.watchVideo(youtubeChannel);
        System.out.println("======");
        chaitanya.subscribe(youtubeChannel);
    }
}

class YoutubeChannel{
    private List<YoutubeSubscriber> subscribers = new ArrayList<>();
    public String video;

    public void addSubscriber(YoutubeSubscriber subscriber){
        subscribers.add(subscriber);
    }

    public void uploadVideo(String video){
        this.video = video;
        notifySubscribers();
    }

    private void notifySubscribers(){
        for (YoutubeSubscriber subscriber : subscribers){
            System.out.println("Notifying subscriber " + subscriber.name + " about video: " + video);
        }
    }
}

class YoutubeSubscriber {
    public String name;
    public YoutubeSubscriber(String name){
        this.name = name;
    }
    public void subscribe(YoutubeChannel channel){
        System.out.println(name + " is subscribing to channel ");
        channel.addSubscriber(this);
    }
    public void watchVideo(YoutubeChannel channel){
        System.out.println(name + " is watching video " + channel.video);
    }
}
