import java.util.Scanner;

public class prime {
    public static void main(String[] args) {
        Scanner define = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = define.nextInt();

        System.out.println("Prime numbers up to " + n + ":");

        for (int num = 2; num <= n; num++) {
            boolean isPrime = true;

            for (int i = 2; i * i <= num; i++) {
                if (num % i == 0) {
                    isPrime = false;
                    break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }
    }
}
// Abstract class: The template
abstract class Animal {
    // Abstract method: No implementation, must be overridden by subclasses
    abstract void makeSound();

    // Regular (concrete) method: Shared functionality
    void sleep() {
        System.out.println("Zzz...");
    }
}

// Subclass providing the specific implementation
class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Woof!");
    }
}

// Subclass providing a different implementation
class Cat extends Animal {
    @Override
    void makeSound() {
        System.out.println("Meow!");
    }
}

public class Main {
    public static void main(String[] args) {
        // Animal myAnimal = new Animal(); // ERROR: Cannot instantiate an abstract class
        
        Animal myDog = new Dog(); // Hiding the Dog implementation behind the Animal abstraction
        myDog.makeSound(); // Outputs: Woof!
        myDog.sleep();     // Outputs: Zzz...
        
        Animal myCat = new Cat();
        myCat.makeSound(); // Outputs: Meow!
    }
}