package org.example.LLDQuestions.ELevator;

import java.util.*;
import java.util.stream.Collectors;

public class ElevatorDesign {
    static void main() {
        Building building = new Building();
        Elevator e1 = new Elevator(0, 0);
        Elevator e2 = new Elevator(1, 19);
        building.setLifts(List.of(e1,e2));

        Request r1 = new Request(2, Direction.UP);
        Request r2 = new Request(4, Direction.DOWN);

        building.callElevator(r1);
        building.callElevator(r2);
        building.callElevator(new Request(10, Direction.UP));
        building.callElevator(new Request(19, Direction.DOWN));

    }
}

enum Direction{
    UP, DOWN, IDLE
}
enum State{
    MOVING, STOPPED, IDLE
}
class Elevator{
    int elevatorId;
    Direction direction = Direction.IDLE;
    State state = State.IDLE;
    int currentFloor;
    Queue<Integer> upQueue = new PriorityQueue<>(Comparator.naturalOrder());
    Queue<Integer> downQueue = new PriorityQueue<>(Comparator.reverseOrder());

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public int getElevatorId() {
        return elevatorId;
    }

    public void setElevatorId(int elevatorId) {
        this.elevatorId = elevatorId;
    }

    public State getState() {
        return state;
    }

    public void setState(State state) {
        this.state = state;
    }

    public int getCurrentFloor() {
        return currentFloor;
    }

    public void setCurrentFloor(int currentFloor) {
        this.currentFloor = currentFloor;
    }

    public Queue<Integer> getUpQueue() {
        return upQueue;
    }

    public void setUpQueue(Queue<Integer> upQueue) {
        this.upQueue = upQueue;
    }

    public Queue<Integer> getDownQueue() {
        return downQueue;
    }

    public void setDownQueue(Queue<Integer> downQueue) {
        this.downQueue = downQueue;
    }

    void open(){
        System.out.println("Doors opened at floor: "+ currentFloor);
    }
    void close(){
        System.out.println("Doors closed at floor: "+ currentFloor);
    }
    void move(){
        if(direction==Direction.UP && !upQueue.isEmpty()){
            currentFloor = upQueue.poll();
            open();
            close();
            if(!upQueue.isEmpty()){
                direction = downQueue.isEmpty() ? Direction.IDLE : Direction.DOWN;
                state = downQueue.isEmpty() ? State.IDLE : State.MOVING;
            }
        }else if(direction==Direction.DOWN && !downQueue.isEmpty()){
            currentFloor = downQueue.poll();
            open();
            close();
            if(!downQueue.isEmpty()){
                direction = upQueue.isEmpty() ? Direction.IDLE : Direction.UP;
                state = upQueue.isEmpty() ? State.IDLE : State.MOVING;
            }
        }
    }

    public Elevator(int elevatorId, int currentFloor) {
        this.elevatorId = elevatorId;
        this.currentFloor = currentFloor;
    }

    @Override
    public String toString() {
        return "Elevator{" +
                "elevatorId=" + elevatorId +
                ", direction=" + direction +
                ", state=" + state +
                ", currentFloor=" + currentFloor +
                ", upQueue=" + upQueue +
                ", downQueue=" + downQueue +
                '}';
    }
}
class Floor{
    int floorNumber;
    Floor(int floorNumber) { this.floorNumber = floorNumber; }
}
class Building{
    List<Floor> floors = new ArrayList<>();
    List<Elevator> lifts = new ArrayList<>();

    void callElevator(Request request){
        System.out.println("called elevator from floor:"+ request.floorNumber + " in direction "+ request.direction);
        lifts.stream()
                .filter(lift -> lift.direction == request.direction || lift.direction == Direction.IDLE)
                .min(Comparator.comparing(lift -> Math.abs(lift.getCurrentFloor() - request.floorNumber)))
                .ifPresent(lift->{
                    System.out.println("Elevator fetched:::"+ lift);
                    if(request.direction == Direction.UP){
                        System.out.println("lift:"+ lift.elevatorId+" moving up, added floor:"+request.floorNumber);
                        lift.upQueue.add(request.floorNumber);
                    }else{
                        System.out.println("lift:"+lift.elevatorId+" moving down, added floor:"+request.floorNumber);
                        lift.downQueue.add(request.floorNumber);
                    }
                    lift.direction = request.direction;
                    lift.state = State.MOVING;
                    lift.move();
                });
    }

    public List<Floor> getFloors() {
        return floors;
    }

    public void setFloors(List<Floor> floors) {
        this.floors = floors;
    }

    public List<Elevator> getLifts() {
        return lifts;
    }

    public void setLifts(List<Elevator> lifts) {
        this.lifts = lifts;
    }
}
class Request{
    int floorNumber;
    Direction direction;

    public Request(int floorNumber, Direction direction) {
        this.floorNumber = floorNumber;
        this.direction = direction;
        System.out.println("Created Request ::: from floor: "+ floorNumber + ":::in direction:"+direction);
    }
}