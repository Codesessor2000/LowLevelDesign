package org.example.DesignPatterns.BehaviouralDesignPatterns.MediatorDesignPattern;

import java.util.ArrayList;
import java.util.List;

public class MediatorDemo {
    static void main() {
        AuctionMediator am = new AuctionHouse();
        Bidder b1 = new Bidder("chaitanya", am);
        Bidder b2 = new Bidder("samruddhi", am);
        Bidder b3 = new Bidder("utkarsha", am);

        am.registerBidder(b1);
        am.registerBidder(b2);
        am.registerBidder(b3);

//        am.placeBid(b1, 100);
//        am.placeBid(b2,300);
//        am.placeBid(b3, 1000);

        b1.placeBid(20);
        b2.placeBid(30);
        b3.placeBid(50);
    }
}
interface AuctionMediator{
    void registerBidder(Bidder b);
    void placeBid(Bidder b, int amount);
}

class AuctionHouse implements AuctionMediator{
    private List<Bidder> bidders = new ArrayList<>();

    @Override
    public void registerBidder(Bidder bidder){
        bidders.add(bidder);
    }
    @Override
    public void placeBid(Bidder bidder, int amount){
        System.out.println(bidder.name + " placed a bid of: " + amount);
        for(Bidder b : bidders){
            if(b!=bidder){
                b.receiveBid(bidder, amount);
            }
        }
    }
}
class Bidder{
    public String name;
    private AuctionMediator auctionMediator;
    public Bidder(String name, AuctionMediator auctionMediator){
        this.name = name;
        this.auctionMediator = auctionMediator;
    }

    public void placeBid(int amount){
        auctionMediator.placeBid(this, amount);
    }

    public void receiveBid(Bidder b, int amount){
        System.out.println(name + " is notified: "+ b.name + " placed a bid of amount: "+amount);
    }
}
