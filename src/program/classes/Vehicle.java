package program.classes;

public abstract class Vehicle {

    // Private attribute
    private String model;

    // Constructor with initialization
    public Vehicle(String model) {
        this.model = model;
    }

    // Abstract Method
    public abstract void startEngine();

    // A method to get vehicle Information
    public String getVehicleInfo() {
        return "Model: " + this.model;
    }
}
