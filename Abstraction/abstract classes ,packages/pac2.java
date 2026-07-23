class Compartment {
    private int height;
    private int width;
    private int breadth;

    // Constructor
    public Compartment(int h, int w, int b) {
        height = h;
        width = w;
        breadth = b;
    }

    // toString to display
    public String toString() {
        return "Height: " + height + ", Width: " + width + ", Breadth: " + breadth;
    }
}

public class pac2 {
    public static void main(String[] args) {
        Compartment c1 = new Compartment(10, 20, 30);
        Compartment c2 = new Compartment(12, 22, 32);
        Compartment c3 = new Compartment(15, 25, 35);

        System.out.println("Compartment 1: " + c1);
        System.out.println("Compartment 2: " + c2);
        System.out.println("Compartment 3: " + c3);
    }
}