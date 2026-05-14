package Day04;

// Base class
class Animal {

    void speak() {
        System.out.println("Animal makes a sound");
    }

    String checkHealth() {
        return "Normal";
    }
}

// Dog class
class Dog extends Animal {

    @Override
    void speak() {
        System.out.println("Dog barks: Woof!");
    }
}

// Cat class
class Cat extends Animal {

    @Override
    void speak() {
        System.out.println("Cat meows: Meow!");
    }
}

// Tiger class
class Tiger extends Cat {

    @Override
    void speak() {
        super.speak(); // Calls Cat's speak()
        System.out.println("TIGER ROARS!");
    }

    @Override
    String checkHealth() {
        return "Danger: High Heart Rate";
    }
}

// Main class
public class SoundDemo {

    public static void main(String[] args) {

        // Polymorphism
        Animal[] jungle = {
            new Dog(),
            new Cat(),
            new Tiger()
        };

        // Runtime method selection
        for (Animal animal : jungle) {
            animal.speak();
            System.out.println("Health Status: " + animal.checkHealth());
            System.out.println();
        }
    }
}