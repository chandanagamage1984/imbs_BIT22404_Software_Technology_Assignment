
import concrete.classes.Car;
import concrete.classes.Motorcycle;

public class Program {

    public static void main(String[] args) {
        // Initializing objects
        Car honda = new Car("Civic",4);
        Motorcycle kawasaki = new Motorcycle("Ninja 500",451);
        
        // Calling honda object
        System.out.println(honda.getVehicleInfo());
        honda.startEngine();
        
        // Calling kawasaki object
        System.out.println(kawasaki.getVehicleInfo());
        kawasaki.startEngine();
    }
}
