import java.io.*;
import java.util.*;
public class Animal {
        // Fields
        private String name;
        
        // Constructor
        public Animal(String name) {
            this.name = name;
        }
        
        // Method
        public void makeSound() {
            System.out.println(name + " makes a sound.");
        }
    }

    // Inheritance
    public class Dog extends Animal {
        public Dog(String name) {
            super(name);
        }
        
        @Override
        public void makeSound() {
            System.out.println(super.name + " barks.");
        }
    }

    public class Main {
        public static void main(String[] args) {
            Animal myDog = new Dog("Buddy");
            myDog.makeSound(); // Outputs: Buddy barks.
        }
    }
