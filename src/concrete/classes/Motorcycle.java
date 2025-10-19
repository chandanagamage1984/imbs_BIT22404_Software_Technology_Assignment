package concrete.classes;

import program.classes.Vehicle;

public class Motorcycle extends Vehicle {

    private int engineCC;

    /**
     * This is the constructor for the Motorcycle class.
     * @param model => The model of the motorcycle.
     * @param engineCC => The engine capacity of the motorcycle.
     */
    public Motorcycle(String model, int engineCC) {
        // Calling the constructor of the parent class (Vehicle).
        super(model);
        this.engineCC = engineCC;
    }

    // Super class method startEngine() is overrided here
    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started...");
    }
}
