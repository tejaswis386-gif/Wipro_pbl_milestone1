class Fruit {
    String name, taste, size;

    Fruit(String name, String taste, String size) {
        this.name = name;
        this.taste = taste;
        this.size = size;
    }

    void eat() {
        System.out.println(name + " tastes " + taste);
    }
}

class Apple extends Fruit {
    Apple(String size) {
        super("Apple", "sweet", size);
    }

    @Override
    void eat() {
        System.out.println("Eating Apple. It tastes sweet and juicy.");
    }
}

class Orange extends Fruit {
    Orange(String size) {
        super("Orange", "sour", size);
    }

    @Override
    void eat() {
        System.out.println("Eating Orange. It tastes sour and citrusy.");
    }
}

public class p1 {
    public static void main(String[] args) {
        Fruit a = new Apple("Medium");
        Fruit o = new Orange("Large");
        a.eat();
        o.eat();
    }
}