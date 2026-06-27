package org.example.DesignPatterns.BehaviouralDesignPatterns.StrategyDesignPattern;

public class GoodDesign {
    static void main() {
        CreditCardPaymentMehtod ccpm = new CreditCardPaymentMehtod();
        PaymentProcessor1 pp1 = new PaymentProcessor1(ccpm);
        pp1.processPayment();

        DebitCardPaymentMehtod dcpm = new DebitCardPaymentMehtod();
        PaymentProcessor1 pp2 = new PaymentProcessor1(dcpm);
        pp2.processPayment();

        CashPaymentMehtod cpm = new CashPaymentMehtod();
        PaymentProcessor1 pp3 = new PaymentProcessor1(cpm);
        pp3.processPayment();

        PaymentProcessor1 pp4 = new PaymentProcessor1(new CryptoPaymentMehtod());
        pp4.processPayment();

        pp4.setPaymentMehtod(new CashPaymentMehtod());
        pp4.processPayment();
    }
}

interface PaymentMehtod{
    void process();
}
class CreditCardPaymentMehtod implements PaymentMehtod{
    @Override
    public void process() {
        System.out.println("Credit Card Payment");
    }
}
class DebitCardPaymentMehtod implements PaymentMehtod{
    @Override
    public void process() {
        System.out.println("Debit Card Payment");
    }
}
class CryptoPaymentMehtod implements PaymentMehtod{
    @Override
    public void process() {
        System.out.println("Crypto Payment");
    }
}
class CashPaymentMehtod implements PaymentMehtod{
    @Override
    public void process() {
        System.out.println("Cash Payment");
    }
}
class PaymentProcessor1{
    private PaymentMehtod paymentMehtod;

    public PaymentProcessor1(PaymentMehtod paymentMehtod) {
        this.paymentMehtod = paymentMehtod;
    }
    public void processPayment() {
        paymentMehtod.process();
    }
    public void setPaymentMehtod(PaymentMehtod paymentMehtod) {
        this.paymentMehtod = paymentMehtod;
    }
}
