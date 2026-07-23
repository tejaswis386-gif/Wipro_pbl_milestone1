// Q1: Create interface Vehicle with default method
interface Vehicle {
    default void message() {
        System.out.println("Inside Vehicle");
    }
}

// Q1: Create interface FourWheeler with default method
interface FourWheeler {
    default void message() {
        System.out.println("Inside FourWheeler");
    }
}

// Q1: Create class Car implementing both interfaces
class Car implements Vehicle, FourWheeler {
    // Override because both interfaces have same default method
    @Override
    public void message() {
        // Call Vehicle interface's default method
        Vehicle.super.message(); 
        System.out.println("Inside Car");
    }
}

// Main class to test
public class I2 {
    public static void main(String[] args) {
        Car c = new Car();
        c.message(); // call message method
    }
}