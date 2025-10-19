package concrete.classes;

import program.classes.Vehicle;

public class Car extends Vehicle {

    private int numberOfDoors;

    /**
     * This is the constructor for the Car class.
     * @param model => The model of the car.
     * @param numberOfDoors => The number of doors the car has.
     */
    public Car(String model, int numberOfDoors) {
        // Calling the constructor of the parent class (Vehicle).
        super(model);
        this.numberOfDoors = numberOfDoors;
    }

    // Super class method startEngine() is overrided here
    @Override
    public void startEngine() {
        System.out.println("Car engine started...");
    }
}
