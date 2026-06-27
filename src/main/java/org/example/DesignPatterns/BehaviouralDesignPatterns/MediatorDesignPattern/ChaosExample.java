package org.example.DesignPatterns.BehaviouralDesignPatterns.MediatorDesignPattern;

import java.util.Arrays;

public class ChaosExample {
    static void main() {
        Bidder1 b1 = new Bidder1("chaitanya");
        Bidder1 b2 = new Bidder1("samruddhi");
        Bidder1 b3 = new Bidder1("utkarsha");
        Bidder1[] bidders = {b1, b2, b3};

        b1.placeBid(1000, bidders);
        b2.placeBid(2000, bidders);
        b3.placeBid(10000, bidders);

        b2.placeBidWIthNotification(4000, bidders);
        b1.placeBidWIthNotification(500000, bidders);
    }
}

class Bidder1 {
    String name;
    int bid;
    public Bidder1(String name){
        this.name = name;
    }
    public void placeBid(int amount, Bidder1[] bidders) {
        this.bid = amount;
        System.out.println(name + " placed a bid: " + amount);

        for(Bidder1 b : bidders){
            if(b!=this){
                b.receiveBid(this, amount);
            }
        }
    }

    public void placeBidWIthNotification(int amount, Bidder1[] bidders){
        this.bid = amount;
        System.out.println("This is a placeBidWithNotification");

        for(Bidder1 b : bidders){
            if(b!=this){
                receiveBidNotification(this, amount);
            }
        }
    }

    public void receiveBidNotification(Bidder1 b, int amount){
        System.out.println("this is a receiveBidNotification");
        System.out.println("Notification: "+b.name+" placed a bid of amount: "+amount);
    }

    public void receiveBid(Bidder1 b, int amount){
        System.out.println(name + " is notified: "+ b.name+" placed a bid of amount: "+amount);
    }
}