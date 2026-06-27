package org.example.DesignPatterns.BehaviouralDesignPatterns.StrategyDesignPattern;

public class BadDesign {
    static void main() {
        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("CASH");

        paymentProcessor.processPayment("CREDIT_CARD");

        paymentProcessor.processPayment("DEBIT CARD");
    }
}

class PaymentProcessor {
    public void processPayment(String paymentMethod) {
        if (paymentMethod.equals("CASH")) {
            System.out.println("Paying with Cash");
        } else if (paymentMethod.equals("DEBIT CARD")) {
            System.out.println("Paying with Debit Card");
        } else if (paymentMethod.equals("CREDIT_CARD")) {
            System.out.println("Paying with Credit Card");
        } else if(paymentMethod.equals("Crypto")){
            System.out.println("Paying with Crypto");
        } else {
            System.out.println("Paying method not supported");
        }
    }
}
