package org.example.LLDQuestions.ParkingLot;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class ParkingLotDemo {
    static void main() {
        ParkingLot parkingLot = ParkingLot.getParkingLot();
        ParkingFloor f1 = new ParkingFloor();
        ParkingFloor f2 = new ParkingFloor();

        ArrayList<ParkingSpot> f1Spots = new ArrayList<>();
        f1Spots.add(new ParkingSpot(101, SpotType.SMALL));
        f1Spots.add(new ParkingSpot(102, SpotType.SMALL));
        f1Spots.add(new ParkingSpot(103, SpotType.MEDIUM));
        f1Spots.add(new ParkingSpot(104, SpotType.MEDIUM));
        f1Spots.add(new ParkingSpot(105, SpotType.LARGE));
        f1Spots.add(new ParkingSpot(106, SpotType.LARGE));

        f1.setParkingSpots(f1Spots);

        ArrayList<ParkingSpot> f2Spots = new ArrayList<>();
        f2Spots.add(new ParkingSpot(201, SpotType.SMALL));
        f2Spots.add(new ParkingSpot(202, SpotType.SMALL));
        f2Spots.add(new ParkingSpot(203, SpotType.MEDIUM));
        f2Spots.add(new ParkingSpot(204, SpotType.MEDIUM));
        f2Spots.add(new ParkingSpot(205, SpotType.LARGE));
        f2Spots.add(new ParkingSpot(206, SpotType.LARGE));

        f2.setParkingSpots(f2Spots);
        ArrayList<ParkingFloor> floors = new ArrayList<>();
        floors.add(f1);floors.add(f2);

        parkingLot.setFloors(floors);

        Vehicle bike = new Vehicle("BIKE4864", VehicleType.BIKE);
        Ticket t1 = parkingLot.parkVehicle(bike);
        System.out.println(t1);

        Vehicle car = new Vehicle("CAR864", VehicleType.BIKE);
        Ticket t2 = parkingLot.parkVehicle(car);
        System.out.println(t2);

        parkingLot.exitVehicle(t1);

    }
}

//Spot categories
enum SpotType{
    SMALL, MEDIUM, LARGE
}

//Vehicle categories
enum VehicleType{
    BIKE(SpotType.SMALL), CAR(SpotType.MEDIUM), TRUCK(SpotType.LARGE);

    private SpotType spotType;

    VehicleType(SpotType spotType) {
        this.spotType = spotType;
    }

    public SpotType getSpotType(){
        return spotType;
    }
}

//Parking Spot has a SpotType
class ParkingSpot{
    private int spotId;
    private SpotType spotType;
    private boolean isOccupied;

    public ParkingSpot(int spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
        this.isOccupied = false;
    }

    public int getSpotId() {
        return spotId;
    }

    public void setSpotId(int spotId) {
        this.spotId = spotId;
    }

    public SpotType getSpotType() {
        return spotType;
    }

    public void setSpotType(SpotType spotType) {
        this.spotType = spotType;
    }

    public boolean isOccupied() {
        return isOccupied;
    }

    public void setOccupied(boolean occupied) {
        isOccupied = occupied;
    }

    @Override
    public String toString() {
        return "ParkingSpot{" +
                "spotId=" + spotId +
                ", spotType=" + spotType +
                ", isOccupied=" + isOccupied +
                '}';
    }
}

//ParkingFloor has ParkingSpots
//Parking Floor has a method to find an available spot if any
class ParkingFloor{
    private ArrayList<ParkingSpot> parkingSpots;

    public ArrayList<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void setParkingSpots(ArrayList<ParkingSpot> parkingSpots) {
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot findAvailable(SpotType spotType){
        return parkingSpots.stream()
                .filter(spot-> spot.getSpotType().equals(spotType) && !spot.isOccupied())
                .findFirst().orElse(null);
    }
}

//ParkingLot has ParkingFloor(s)
//ParkingLot has a method for parking a vehicle and returning a ticket
//ParkingLot has a method for exiting the vehicle and calculationg the fees using the ticket
class ParkingLot{
    private ArrayList<ParkingFloor> floors;

    public ArrayList<ParkingFloor> getFloors() {
        return floors;
    }

    public void setFloors(ArrayList<ParkingFloor> floors) {
        this.floors = floors;
    }

    private static ParkingLot parkingLot;

    public static ParkingLot getParkingLot(){
        if(parkingLot == null){
            parkingLot =  new ParkingLot();
        }
        return parkingLot;
    }

    public Ticket parkVehicle(Vehicle vehicle){
        SpotType spotType = vehicle.getVehicleType().getSpotType();
        ParkingSpot parkingSpot = null;

        for(ParkingFloor floor : floors){
            parkingSpot = floor.findAvailable(spotType);
            if(parkingSpot!=null) break;
        }
        if(parkingSpot!=null){
            parkingSpot.setOccupied(true);
            return new Ticket(parkingSpot, vehicle);
        }
        System.out.println("Spot not available");
        return null;
    }

    public void exitVehicle(Ticket ticket){
        ticket.getParkingSpot().setOccupied(false);
        int fee = new ParkingFees().calculateFee(ticket);
        System.out.println("Fee for vehicle " + ticket.getVehicle().getLicencePlate() + " is ₹" + fee);
    }
}

//Parking Ticket has a ParkingSpot and a Vehicle associated with it.
class Ticket{
    private ParkingSpot parkingSpot;
    private Vehicle vehicle;
    private LocalDateTime entryTime;
    public Ticket(ParkingSpot parkingSpot, Vehicle vehicle){
        this.parkingSpot = parkingSpot;
        this.vehicle = vehicle;
        this.entryTime = LocalDateTime.now();
    }

    public ParkingSpot getParkingSpot() {
        return parkingSpot;
    }

    public void setParkingSpot(ParkingSpot parkingSpot) {
        this.parkingSpot = parkingSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public void setEntryTime(LocalDateTime entryTime) {
        this.entryTime = entryTime;
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "parkingSpot=" + parkingSpot +
                ", vehicle=" + vehicle +
                ", entryTime=" + entryTime +
                '}';
    }
}

//Vehicle has a vehicleType
class Vehicle{
    private String licencePlate;
    private VehicleType vehicleType;

    public Vehicle(String licencePlate, VehicleType vehicleType){
        this.licencePlate = licencePlate;
        this.vehicleType = vehicleType;
    }

    public String getLicencePlate() {
        return licencePlate;
    }

    public void setLicencePlate(String licencePlate) {
        this.licencePlate = licencePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(VehicleType vehicleType) {
        this.vehicleType = vehicleType;
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "licencePlate='" + licencePlate + '\'' +
                ", vehicleType=" + vehicleType +
                '}';
    }
}

//ParkingFees offers a method to calculate the fees per hour that the vehicle has been on the specific spot
class ParkingFees{
    private int ratePerHour = 20;
    public int calculateFee(Ticket ticket) {
        long hours = ChronoUnit.HOURS.between(ticket.getEntryTime(), LocalDateTime.now());
        if(hours == 0) hours = 1;
        return (int)(hours * ratePerHour);
    }
}