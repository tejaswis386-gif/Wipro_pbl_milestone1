import java.util.Random;

// Abstract Class
abstract class Compartment {
    public abstract String notice();
}

// Child Classes
class FirstClass extends Compartment {
    public String notice() {
        return "This is First Class Compartment";
    }
}

class Ladies extends Compartment {
    public String notice() {
        return "This is Ladies Compartment";
    }
}

class General extends Compartment {
    public String notice() {
        return "This is General Compartment";
    }
}

class Luggage extends Compartment {
    public String notice() {
        return "This is Luggage Compartment";
    }
}

// Main Class
public class ac1 {
    public static void main(String[] args) {
        Compartment[] comp = new Compartment[10]; // array of size 10
        Random rand = new Random();

        for(int i = 0; i < 10; i++) {
            int num = rand.nextInt(4) + 1; // 1 to 4 random number

            // Polymorphism: parent reference, child object
            if(num == 1) {
                comp[i] = new Luggage();
            } else if(num == 2) {
                comp[i] = new Ladies();
            } else if(num == 3) {
                comp[i] = new General();
            } else {
                comp[i] = new FirstClass();
            }

            System.out.println(comp[i].notice()); // dynamic method call
        }
    }
}