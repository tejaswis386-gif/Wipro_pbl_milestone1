// Custom Exception
class InvalidAgeException extends Exception {
    InvalidAgeException(String msg){
        super(msg);
    }
}

public class I8 {
    public static void main(String[] args) {
        try {
            if(args.length!= 2)
                throw new ArrayIndexOutOfBoundsException("Enter name and age");

            String name = args[0];
            int age = Integer.parseInt(args[1]);

            if(age < 18 || age >= 60)
                throw new InvalidAgeException("Age should be >=18 and <60");

            System.out.println("Name: " + name);
            System.out.println("Age: " + age);

        } catch(NumberFormatException e){
            System.out.println("NumberFormatException: Age must be number");
        } catch(InvalidAgeException e){
            System.out.println(e.getMessage());
        } catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e.getMessage());
        }
    }
}