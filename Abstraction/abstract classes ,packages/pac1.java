class Foundation {
    private int var1 = 10;      // private - only same class
    int var2 = 20;              // default - only same package
    protected int var3 = 30;    // protected - same package + subclass
    public int var4 = 40;       // public - everywhere
}

public class pac1 {
    public static void main(String[] args) {
        Foundation f = new Foundation();
        
        // f.var1 = 10; // ERROR: private - not accessible
        // f.var2 = 20; // OK here because same file. Different package aithe ERROR
        // f.var3 = 30; // OK here. Different package aithe ERROR
        System.out.println("var4 = " + f.var4); // OK: public

        System.out.println("\nResult:");
        System.out.println("Only public variable var4 is accessible outside package");
        System.out.println("private, default, protected are NOT accessible outside package");
    }
}