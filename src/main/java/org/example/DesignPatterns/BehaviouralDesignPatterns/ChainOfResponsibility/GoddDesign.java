package org.example.DesignPatterns.BehaviouralDesignPatterns.ChainOfResponsibility;

public class GoddDesign {
    static void main() {
        Approver supervisor = new Supervisor();
        Approver manager = new Manager();
        Approver director = new Director();

        supervisor.setNextApprover(manager);
        manager.setNextApprover(director);

        supervisor.processLeaveRequest(1);
        supervisor.processLeaveRequest(5);
        supervisor.processLeaveRequest(10);
        supervisor.processLeaveRequest(20);
    }
}

abstract class Approver{
    protected Approver nextApprover;

    public void setNextApprover(Approver nextApprover){
        this.nextApprover = nextApprover;
    }

    public abstract void processLeaveRequest(int leaveDays);
}

class Supervisor extends Approver{
    @Override
    public void processLeaveRequest(int leaveDays){
        if(leaveDays<=3){
            System.out.println("Supervisor approved the leave request of "+leaveDays+" day(s)");
        }else if(nextApprover!=null){
            nextApprover.processLeaveRequest(leaveDays);
        }
    }
}
class Manager extends Approver{
    @Override
    public void processLeaveRequest(int leaveDays){
        if(leaveDays<=7){
            System.out.println("Manager approved the leave request of "+leaveDays+" days");
        }else if(nextApprover!=null){
            nextApprover.processLeaveRequest(leaveDays);
        }
    }
}
class Director extends Approver{
    @Override
    public void processLeaveRequest(int leaveDays){
        if(leaveDays<=14){
            System.out.println("Director approved the leave request of "+leaveDays+" days");
        } else if (nextApprover!= null) {
            nextApprover.processLeaveRequest(leaveDays);
        }else{
            System.out.println("Leave Request of " +leaveDays+ " is Denied");
        }
    }
}
