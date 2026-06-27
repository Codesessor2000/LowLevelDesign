package org.example.DesignPatterns.StructuralDesignPatterns.ProxyDesignPattern;

public class Traditional {

    static void main() {
        VideoServiceTraditional vs = new  VideoServiceTraditional();
        vs.playVideo("free", "Dog video");
        vs.playVideo("premium", "Premium video 1");
        vs.playVideo("guest", "VideoDemo");
    }
}
class VideoServiceTraditional {
    public void playVideo(String userType, String videoName){
        if(userType.equals("premium")){
            System.out.println("Streaming PREMIUM video: "+ videoName);
        }else if(userType.equals("free")){
            System.out.println("Streaming FREE video: "+ videoName);
        }else {
            System.out.println("Access denied: Invalid user type.");
        }
    }
}
