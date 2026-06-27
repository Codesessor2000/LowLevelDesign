package org.example.designprinciples.SRP;

public class SRPViolation{

    static void main() {
        BadBaker bb = new BadBaker();
        bb.bake();
        bb.manageInventory();
        bb.manageAccounts();
    }
}
class BadBaker{
    void bake(){
        System.out.println("Baking...");
    }
    void manageInventory(){
        System.out.println("Manage inventory...");
    }
    void manageAccounts(){
        System.out.println("Manage accounts...");
    }
}
