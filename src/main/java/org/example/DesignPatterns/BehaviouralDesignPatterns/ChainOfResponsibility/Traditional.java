package org.example.DesignPatterns.BehaviouralDesignPatterns.ChainOfResponsibility;

public class Traditional {
    static void main() {
        int leaveDays = 10;
        if(leaveDays<=3){
            System.out.println("supervisor approved the leave");
        } else if (leaveDays<=7) {
            System.out.println("Manager approved the leave");
        } else if (leaveDays<=14) {
            System.out.println("Director approved the leave");
        } else {
            System.out.println("Leave NOT approved");
        }
    }
}
