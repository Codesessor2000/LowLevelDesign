package org.example.designprinciples.SRP;

public class SingleResponsibilityDemo {
    static void main() {
        Baker baker = new Baker();
        AccountManager accountManager = new AccountManager();
        InventoryManager inventoryManager = new InventoryManager();
        baker.bake();
        accountManager.manageAccounts();
        inventoryManager.manageInventory();

    }
}

class Baker{
    public void bake(){
        System.out.println("Baking...");
    }
}
class InventoryManager{
    public void manageInventory(){
        System.out.println("Managing Inventories...");
    }
}
class AccountManager{
    public void manageAccounts(){
        System.out.println("Managing Accounts...");
    }
}

