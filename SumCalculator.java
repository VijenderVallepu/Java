public class SumCalculator {
    public static void main(String[] args) {
        int sum = 0;

        for (String arg : args) {
            try {
                int number = Integer.parseInt(arg);  
                sum += number;
            } catch (NumberFormatException e) {
                System.out.println("Invalid number: " + arg);
            }
        }

        System.out.println("The sum is: " + sum);
    }
}