package org.example.DesignPatterns.StructuralDesignPatterns.ProxyDesignPattern;

import java.util.HashMap;
import java.util.Map;

public class ProxyDemo {
    static void main() {
        RealVideoService rvs = new RealVideoService();
        ProxyVideoService pvs = new ProxyVideoService(rvs);
        System.out.println("========================================");
        pvs.playVideo("free", "Free Video 1");
        pvs.playVideo("premium", "Premium Video 2");
        pvs.playVideo("free", "Premium Video 3");

        System.out.println("========================================");
        for(int i = 1; i < 7; i++){
            pvs.playVideo("free1", "FREE Video");
            System.out.println("------------------------");
        }
    }
}

interface VideoServiceInterface{
    void playVideo(String userType, String videoName);
}

class RealVideoService implements VideoServiceInterface{
    @Override
    public void playVideo(String userType, String videoName) {
        System.out.println("playing video "+ videoName);
    }
}

class ProxyVideoService implements VideoServiceInterface{
    private RealVideoService realVideoService;
    private Map<String, String> cachedVideos = new HashMap<>();
    private Map<String, Integer> requestCounts = new HashMap<>();

    public ProxyVideoService(RealVideoService realVideoService) {
        this.realVideoService = realVideoService;
    }

    @Override
    public void playVideo(String userType, String videoName) {
        if(!userType.equals("premium") && videoName.startsWith("Premium")){
            System.out.println("Access DENIED: not a premium user");
            return;
        }

        //limit requests
        System.out.println("BEFORE request count for "+userType+" : "+requestCounts.getOrDefault(userType, 0));
        if(requestCounts.getOrDefault(userType, 0) > 5){
            System.out.println("Access DENIED: too many requests");
            return;
        }

        //cache videos
        if(cachedVideos.containsKey(videoName)){
            System.out.println("Playing CACHED video "+ videoName);
        } else{
            realVideoService.playVideo(userType, videoName);
            cachedVideos.put(videoName, videoName);
        }
        requestCounts.put(userType, requestCounts.getOrDefault(userType, 0)+1);
        System.out.println("AFTER request count for "+userType+" : "+requestCounts.get(userType));
    }
}
