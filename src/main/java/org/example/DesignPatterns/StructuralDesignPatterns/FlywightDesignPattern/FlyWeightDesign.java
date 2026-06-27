package org.example.DesignPatterns.StructuralDesignPatterns.FlywightDesignPattern;

import java.util.HashMap;
import java.util.Map;

public class FlyWeightDesign {
    static void main() {
        System.out.println("Placing 6 Pawns");
        Pawn p1 = PawnFactory.getPawn("White");     p1.render(0,1);
        Pawn p2 = PawnFactory.getPawn("White");     p1.render(1,1);
        Pawn p3 = PawnFactory.getPawn("White");     p1.render(2,1);
        Pawn p4 = PawnFactory.getPawn("Black");     p1.render(0,6);
        Pawn p5 = PawnFactory.getPawn("Black");     p1.render(1,6);
        Pawn p6 = PawnFactory.getPawn("Black");     p1.render(2,6);

        System.out.println("Result");
        System.out.println("Paws on Board:::"+ 6);
        System.out.println("Pawns in memory:::"+PawnFactory.totalObjects());
    }
}

class Pawn{
    private String color;
    private String icon;
    public Pawn(String color, String icon) {
        this.color = color;
        this.icon = icon;
        System.out.println("New Pawn Created: "+ color);
    }

    public void render(int x, int y){
        System.out.println(icon +" " + color + " is at position(" + x + ","+y+ ")");
    }
}
class PawnFactory{
    private static Map<String, Pawn> cache = new HashMap<String, Pawn>();

    static Pawn getPawn(String color){
        if(!cache.containsKey(color)){
            String icon = color.equals("White") ? "[]" : "[-]";
            cache.put(color, new Pawn(color, icon));
        } else {
            System.out.println("Reusing existing Pawn for color: "+ color);
        }
        return cache.get(color);
    }

    static int totalObjects(){
        return cache.size();
    }
}
