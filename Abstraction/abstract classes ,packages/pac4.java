// Interface 1
interface Playable {
    void play();
}

// music package lo unna Instrument class
abstract class Instrument {
    public abstract void play();
}

// Veena class extends Instrument and implements Playable
class Veena extends Instrument implements Playable {
    public void play() {
        System.out.println("Veena is playing melody");
    }
}

// Saxophone class extends Instrument and implements Playable
class Saxophone extends Instrument implements Playable {
    public void play() {
        System.out.println("Saxophone is playing tune");
    }
}

// Test Class
public class pac4 {
    public static void main(String[] args) {
        // Polymorphism: Instrument reference, child object
        Instrument[] instruments = new Instrument[2];
        
        instruments[0] = new Veena();
        instruments[1] = new Saxophone();
        
        System.out.println("=== MUSIC INSTRUMENTS ===");
        for(int i = 0; i < instruments.length; i++) {
            instruments[i].play(); // dynamic method dispatch
        }
    }
}