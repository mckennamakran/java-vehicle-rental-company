import java.util.ArrayList;

abstract class Vehicle{
    //variables
    private String vehicleID;
    private String brand;
    private double dailyRate;

    //constructor
    public Vehicle (String vehicleID, String brand, double dailyRate){
        this.vehicleID = vehicleID;
        this.brand = brand;
        this.dailyRate = dailyRate;
    }

    //getters
    public String getVehicleID () {
        return vehicleID;
    }

    public String brand() {
        return brand;
    }

    public double getDailyRate(){
        return dailyRate;
    }

    //setters
    public void setVehicleID(String vehicleID) {
        this.vehicleID = vehicleID;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setDailyRate(double dailyRate) {
        this.dailyRate = dailyRate;
    }

    //method
    public void displayDetails() {
        System.out.println("Vehicle ID: " + vehicleID);
        System.out.println("Brand: " + brand);
        System.out.println("Daily Rate: R" + dailyRate);
    }

    public abstract double calculateRentalCost(int days);
}

class Car extends Vehicle {
    //constructor
    public Car(String vehicleID, String brand, double dailyRate){
        super(vehicleID, brand, dailyRate);
    }

    @Override
    public double calculateRentalCost(int days){

        double totalCost = days * getDailyRate();
        double discount = totalCost * 0.10;

        if (days > 7) {
            totalCost = totalCost - discount;
        }

        return totalCost;

    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Car ---");
        super.displayDetails();
    }
}

class Motorcycle extends Vehicle{

    //constructor
    public Motorcycle(String vehicleID, String brand, double dailyRate) {
        super(vehicleID, brand, dailyRate);
    }

    //method
    @Override
    public double calculateRentalCost(int days){

        double totalCost = days * getDailyRate();
        double discount = totalCost * 0.10;

        if (days > 7) {
            totalCost = totalCost - discount;
        }

        return totalCost;
    }

    @Override
    public void displayDetails() {
        System.out.println("\n--- Motorcycle ---");
        super.displayDetails();
    }
}

public class PracticeDelete {
    public static void main(String[] args) {

    Vehicle[] vehicles = {
            new Car("C101", "Toyota", 500),
            new Car("C202", "Omoda", 900),
            new Car("C729", "Bently", 6000),
            new Motorcycle("M483", "Toyota", 300),
            new Motorcycle("M202", "Honda", 280),
            new Motorcycle("M203", "Suzuki", 350)
    };

    System.out.println("===== VEHICLE DETAILS =====");

    for (int i = 0; i < vehicles.length; i++){
        vehicles[i].displayDetails();
    }

    //Rental cost for 10 days
    System.out.println("\n===== RENTAL COST FOR 10 DAYS =====");
    for (int i = 0; i < vehicles.length; i++){
        System.out.println("VehicleID: " + vehicles[i].getVehicleID() + " | Rental Cost: " + vehicles[i].calculateRentalCost(10));
    }

    // Count Cars and Motorcycles
    int carCount = 0, motorcycleCount = 0;

    for (int i = 0; i < vehicles.length; i++){
        if (vehicles[i] instanceof Car){
            carCount++;
        } else if (vehicles[i] instanceof Motorcycle) {
            motorcycleCount++;
        }
    }

    System.out.println("\n===== VEHICLE COUNTS =====");
    System.out.println("Cars: " + carCount);
    System.out.println("Motorcycles: " + motorcycleCount);

    //most expensive
    Vehicle mostExpensive = vehicles[0];

    for (int i = 0; i < vehicles.length; i++){
        if (vehicles[i].getDailyRate() > mostExpensive.getDailyRate()) {
            mostExpensive = vehicles[i];
        }
    }
    mostExpensive.displayDetails();

    //average daily rate
    double total = 0.0;

    for (int i = 0; i < vehicles.length; i++){
        total += vehicles[i].getDailyRate();
    }

    double avg = total / vehicles.length;

    System.out.println("\n===== AVERAGE DAILY RATE =====");
    System.out.printf("Average Daily Rate: R%.2f%n", avg);






    }
}