import java.util.Scanner;

// Custom Exception 1
class NegativeMarksException extends Exception {
    NegativeMarksException(String msg){ super(msg); }
}
// Custom Exception 2
class OutOfRangeException extends Exception {
    OutOfRangeException(String msg){ super(msg); }
}

public class I6 {
    static int checkMarks(int m) throws NegativeMarksException, OutOfRangeException {
        if(m < 0) throw new NegativeMarksException("Marks cannot be negative");
        if(m > 100) throw new OutOfRangeException("Marks should be between 0-100");
        return m;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            for(int i=1; i<=2; i++){
                System.out.print("Enter Student " + i + " Name: ");
                String name = sc.nextLine();
                System.out.print("Enter 3 subject marks: ");
                int m1 = checkMarks(Integer.parseInt(sc.nextLine()));
                int m2 = checkMarks(Integer.parseInt(sc.nextLine()));
                int m3 = checkMarks(Integer.parseInt(sc.nextLine()));
                double avg = (m1+m2+m3)/3.0;
                System.out.println(name + " Average = " + avg);
            }
        } catch(NumberFormatException e){
            System.out.println("NumberFormatException: Enter numbers only");
        } catch(Exception e){
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}