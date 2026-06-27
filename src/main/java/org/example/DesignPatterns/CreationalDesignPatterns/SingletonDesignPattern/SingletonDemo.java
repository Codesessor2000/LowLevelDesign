package org.example.DesignPatterns.CreationalDesignPatterns.SingletonDesignPattern;

public class SingletonDemo {
    static void main() {
        SingleThreadedLogger logger = SingleThreadedLogger.getInstance();
        logger.log("Hello World");

        MultiThreadedSlowLogger mtslogger = MultiThreadedSlowLogger.getLogger();
        mtslogger.log("Hello World");
    }
}

class SingleThreadedLogger{
    public static SingleThreadedLogger logger= null;
    private SingleThreadedLogger(){}

    public static SingleThreadedLogger getInstance(){
        if(logger==null){
            logger = new SingleThreadedLogger();
        }
        return logger;
    }

    public void log(String message){
        System.out.println("SingleThreadedLogger: " + message);
    }
}

class MultiThreadedSlowLogger{
    private static MultiThreadedSlowLogger logger = null;
    private MultiThreadedSlowLogger(){}

    public static synchronized MultiThreadedSlowLogger getLogger(){
        if(logger==null){
            logger = new MultiThreadedSlowLogger();
        }
        return logger;
    }

    public void log(String message){
        System.out.println("MultiThreadedSlowLogger: " + message);
    }
}

class MultiThreadedFastLogger{
    private static MultiThreadedFastLogger logger = null;
    private MultiThreadedFastLogger(){}

    public static MultiThreadedFastLogger getLogger(){
        if(logger==null){
            synchronized (MultiThreadedFastLogger.class){
                if(logger==null){
                    logger = new MultiThreadedFastLogger();
                }
            }
        }
        return logger;
    }
}
