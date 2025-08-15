public class MinMax {
    public static void main(String[] args) {
        
        if (args.length == 0) {
            System.out.println("Usage: java MinMax <num1> <num2> ... <numN>");
            return;
        }

        try {

            int min = Integer.parseInt(args[0]);
            int max = min;


            for (int i = 1; i < args.length; i++) {
                int number = Integer.parseInt(args[i]);
                if (number < min) {
                    min = number;
                }
                if (number > max) {
                    max = number;
                }
            }


            System.out.println("Minimum value: " + min);
            System.out.println("Maximum value: " + max);

        } catch (NumberFormatException e) {
            System.out.println("Please enter only integer values.");
        }
    }
}