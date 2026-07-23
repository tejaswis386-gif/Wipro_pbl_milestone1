public class I5 {
    public static void main(String[] args) {
        try {
            if(args.length!= 5)
                throw new ArrayIndexOutOfBoundsException("Enter exactly 5 integers");

            int sum = 0;
            for(int i = 0; i < 5; i++) {
                sum += Integer.parseInt(args[i]);
            }
            double avg = (double)sum / 5;
            System.out.println("Sum = " + sum);
            System.out.println("Average = " + avg);

        } catch(NumberFormatException e) {
            System.out.println("NumberFormatException: Enter only integers");
        } catch(ArithmeticException e) {
            System.out.println("ArithmeticException: " + e.getMessage());
        } catch(ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }
}