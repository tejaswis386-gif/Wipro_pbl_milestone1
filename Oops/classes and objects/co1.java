class Box {
    // dimensions
    double width;
    double height;
    double depth;

    // parameterized constructor
    Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    // method to return volume
    double volume() {
        return width * height * depth;
    }
}

public class co1 {
    public static void main(String[] args) {
        // object create
        Box myBox = new Box(10, 20, 15);
        
        // volume calculate and print
        double vol = myBox.volume();
        System.out.println("Volume of Box is: " + vol);
    }
}