import java.util.Scanner;
public class java {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] temperatures = new double[7];

        for (int i = 0; i < 7; i++) {
            temperatures[i] = scanner.nextDouble();
        }

       
        double highest = findHighest(temperatures);
        System.out.println("Highest Temperature: " + String.format("%.1f", highest));

        // Find lowest temperature
        double lowest = findLowest(temperatures);
        System.out.println("Lowest Temperature: " + String.format("%.1f", lowest));

        // Calculate average temperature
        double average = calculateAverage(temperatures);
        System.out.println("Average Temperature: " + String.format("%.2f", average));
    }

    public static double findHighest(double[] temperatures) {
        double highest = temperatures[0];
        for (double temperature : temperatures) {
            if (temperature > highest) {
                highest = temperature;
            }
        }
        return highest;
    }

    public static double findLowest(double[] temperatures) {
        double lowest = temperatures[0];
        for (double temperature : temperatures) {
            if (temperature < lowest) {
                lowest = temperature;
            }
        }
        return lowest;
    }

    public static double calculateAverage(double[] temperatures) {
        double sum = 0;
        for (double temperature : temperatures) {
            sum += temperature;
        }
        return sum / temperatures.length;
    }
}