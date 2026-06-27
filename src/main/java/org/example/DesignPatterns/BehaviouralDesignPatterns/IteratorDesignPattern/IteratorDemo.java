package org.example.DesignPatterns.BehaviouralDesignPatterns.IteratorDesignPattern;

import java.util.ArrayList;
import java.util.Collections;

public class IteratorDemo {
    static void main() {
        PlayList playList = new PlayList();
        playList.addSong("chaiyya chaiyya");
        playList.addSong("Happy Birthday");
        playList.addSong("Gun gun guna");
        playList.addSong("Holi k din");
        System.out.println(playList.getSongs());
        System.out.println("==== Using iterators ====");
        System.out.println("--simple iterator--");
        PlayListIterator simpleIterator = playList.getIterator("simple");
        while (simpleIterator.hasNext()) {
            System.out.println(simpleIterator.next());
        }
        System.out.println("--shuffled iterator--");
        PlayListIterator shuffledIterator = playList.getIterator("shuffled");
        while (shuffledIterator.hasNext()) {
            System.out.println(shuffledIterator.next());
        }

    }
}

interface PlayListIterator{
    boolean hasNext();
    String next();
}

class PlayList{
    ArrayList<String> songs = new ArrayList<>();

    public ArrayList<String> getSongs() {
        return songs;
    }
    public void addSong(String song){
        songs.add(song);
    }
    public PlayListIterator getIterator(String type){
        switch (type){
            case "simple" : return new SimplePlayListIterator(this);
            case "shuffled" : return new ShuffledPlayListIterator(this);
            default: return null;
        }
    }
}

class SimplePlayListIterator implements PlayListIterator{

    private PlayList playList;
    private int index;

    public SimplePlayListIterator(PlayList playList){
        this.playList = playList;
        this.index = 0;
    }
    @Override
    public boolean hasNext() {
        return index < playList.getSongs().size();
    }
    @Override
    public String next() {
        return playList.getSongs().get(index++);
    }
}

class ShuffledPlayListIterator implements PlayListIterator{
    private PlayList playList;
    private int index;
    private ArrayList<String> shuffledSongs;

    public ShuffledPlayListIterator(PlayList playList){
        this.playList = playList;
        this.shuffledSongs = playList.getSongs();
        this.index = 0;
        Collections.shuffle(shuffledSongs);
    }

    @Override
    public boolean hasNext() {
        return index < shuffledSongs.size();
    }

    @Override
    public String next() {
        return shuffledSongs.get(index++);
    }
}

