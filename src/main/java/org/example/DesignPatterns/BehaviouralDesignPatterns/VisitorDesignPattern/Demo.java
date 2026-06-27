package org.example.DesignPatterns.BehaviouralDesignPatterns.VisitorDesignPattern;

public class Demo {
    static void main() {
        Patient[] patients = {
                new ChildPatient(),
                new AdultPatient(),
                new SeniorPatient()
        };
        Visitor doctor = new DiagnosisVisitor();
        Visitor cashier = new BillingVisitor();

        for(Patient p : patients){
            p.accept(doctor);
            p.accept(cashier);
        }
    }
}

interface Patient{
    void accept(Visitor visitor);
}
interface Visitor{
    void visit(ChildPatient patient);
    void visit(AdultPatient patient);
    void visit(SeniorPatient patient);
}

class ChildPatient implements Patient{
    @Override
    public void accept(Visitor visitor){
        visitor.visit(this);
    }
}
class AdultPatient implements Patient{
    @Override
    public void accept(Visitor visitor){
        visitor.visit(this);
    }
}
class SeniorPatient implements Patient{
    @Override
    public void accept(Visitor visitor){
        visitor.visit(this);
    }
}

class DiagnosisVisitor implements Visitor{
    @Override
    public void visit(ChildPatient childPatient){
        System.out.println("Diagnosing child");
    }
    @Override
    public void visit(AdultPatient adultPatient){
        System.out.println("Diagnosing adult");
    }
    @Override
    public void visit(SeniorPatient seniorPatient){
        System.out.println("Diagnosing senior");
    }
}

class BillingVisitor implements Visitor{
    @Override
    public void visit(ChildPatient childPatient){
        System.out.println("Billing child");
    }
    @Override
    public void visit(AdultPatient adultPatient){
        System.out.println("Billing adult");
    }
    @Override
    public void visit(SeniorPatient seniorPatient){
        System.out.println("Billing senior");
    }

}