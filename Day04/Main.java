package Day04;

// Base class
class Animal {
    void speak() {
        System.out.println("Animal makes a sound");
    }
}

// Derived class
class Cat extends Animal {

    // Overriding the speak() method
    @Override
    void speak() {
        System.out.println("Cat meows: Meow!");
    }
}

// Main class to test
public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat();
        cat.speak();
    }
}