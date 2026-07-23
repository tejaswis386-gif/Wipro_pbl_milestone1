class Animal {
    // methods
    void eat() {
        System.out.println("Animal is eating");
    }

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

// Child class
class Bird extends Animal {
    
    // overriding parent methods
    @Override
    void eat() {
        System.out.println("Bird is eating seeds");
    }

    @Override
    void sleep() {
        System.out.println("Bird is sleeping in nest");
    }

    // new method
    void fly() {
        System.out.println("Bird is flying");
    }
}

public class Sample1 {
    public static void main(String[] args) {
        // Animal object
        Animal a = new Animal();
        a.eat();
        a.sleep();

        System.out.println();

        // Bird object
        Bird b = new Bird();
        b.eat();
        b.sleep();
        b.fly();
    }
}