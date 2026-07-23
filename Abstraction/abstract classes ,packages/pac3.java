// Abstract Class
abstract class Vehicle {
    public abstract String getModelName();
    public abstract String getRegistrationNumber();
    public abstract String getOwnerName();
}

// Hero class extends Vehicle
class Hero extends Vehicle {
    private String modelName;
    private String registrationNumber;
    private String ownerName;

    public Hero(String model, String regNo, String owner) {
        modelName = model;
        registrationNumber = regNo;
        ownerName = owner;
    }

    public String getModelName() { 
        return modelName; 
    }
    public String getRegistrationNumber() { 
        return registrationNumber; 
    }
    public String getOwnerName() { 
        return ownerName; 
    }
    
    public int getSpeed() { 
        return 60; 
    }
    public void radio() { 
        System.out.println("Radio is ON in " + modelName); 
    }
}

// Honda class extends Vehicle
class Honda extends Vehicle {
    private String modelName;
    private String registrationNumber;
    private String ownerName;

    public Honda(String model, String regNo, String owner) {
        modelName = model;
        registrationNumber = regNo;
        ownerName = owner;
    }

    public String getModelName() { 
        return modelName; 
    }
    public String getRegistrationNumber() { 
        return registrationNumber; 
    }
    public String getOwnerName() { 
        return ownerName; 
    }
    
    public int getSpeed() { 
        return 120; 
    }
    public void cdplayer() { 
        System.out.println("CD Player is ON in " + modelName); 
    }
}

// Test Class
public class pac3 {
    public static void main(String[] args) {
        Hero h = new Hero("Hero Splendor", "TS09AB1234", "Ravi Kumar");
        
        System.out.println("=== HERO BIKE DETAILS ===");
        System.out.println("Model Name: " + h.getModelName());
        System.out.println("Registration No: " + h.getRegistrationNumber());
        System.out.println("Owner Name: " + h.getOwnerName());
        System.out.println("Speed: " + h.getSpeed() + " kmph");
        h.radio();

        System.out.println();

        Honda hd = new Honda("Honda City", "TS09CD5678", "Sita Reddy");
        
        System.out.println("=== HONDA CAR DETAILS ===");
        System.out.println("Model Name: " + hd.getModelName());
        System.out.println("Registration No: " + hd.getRegistrationNumber());
        System.out.println("Owner Name: " + hd.getOwnerName());
        System.out.println("Speed: " + hd.getSpeed() + " kmph");
        hd.cdplayer();
    }
}