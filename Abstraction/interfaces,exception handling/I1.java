// Interface
interface Playable {
    void play();
}

// Class 1 - Veena
class Veena implements Playable {
    @Override
    public void play() {
        System.out.println("Veena is playing classical music");
    }
}

// Class 2 - Saxophone  
class Saxophone implements Playable {
    @Override
    public void play() {
        System.out.println("Saxophone is playing jazz music");
    }
}

// Main Test Class
public class I1 {
    public static void main(String[] args) {
        // a. Create an instance of Veena and call play()
        Veena v = new Veena();
        v.play();

        // b. Create an instance of Saxophone and call play()
        Saxophone s = new Saxophone();
        s.play();

        // c. Place the above instances in a variable of type Playable and then call play()
        Playable p1 = new Veena();  // Upcasting
        p1.play();

        Playable p2 = new Saxophone(); // Upcasting
        p2.play();
    }
}