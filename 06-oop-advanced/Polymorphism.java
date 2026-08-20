/**
 * W3Schools Java Tutorial: Java Polymorphism
 * Polymorphism means "many forms", and it occurs when we have many classes that are related to each other by inheritance.
 * Polymorphism uses inherited methods to perform different tasks (Method Overriding).
 */

// Base Superclass
class Animal {
    public void animalSound() {
        System.out.println("The animal makes a sound");
    }
}

// Subclass 1
class Pig extends Animal {
    @Override
    public void animalSound() {
        System.out.println("The pig says: wee wee");
    }
}

// Subclass 2
class Dog extends Animal {
    @Override
    public void animalSound() {
        System.out.println("The dog says: bow wow");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        Animal myAnimal = new Animal(); // Animal object
        Animal myPig = new Pig();       // Pig object treated as Animal (Polymorphism)
        Animal myDog = new Dog();       // Dog object treated as Animal (Polymorphism)

        myAnimal.animalSound();
        myPig.animalSound();
        myDog.animalSound();

        // Polymorphic array
        System.out.println("\n--- Polymorphic Array ---");
        Animal[] zoo = {new Animal(), new Pig(), new Dog()};
        for (Animal a : zoo) {
            a.animalSound();
        }
    }
}
