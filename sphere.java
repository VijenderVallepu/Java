import java.io.*;
import java.util.*;
public class sphere {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the radius of the sphere (positive decimal number)0: ");
        double radius = scanner.nextDouble();
        while (radius <= 0) {
            System.out.println("Invalid input. please enter a positive decimal number.");
            System.out.println("Enter the radius of the sphere: ");
            radius = scanner.nextDouble();
        }
        double volume = (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
  
        System.out.println("The volume of sphere is: " + volume);
    }
}