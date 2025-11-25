class Animal {
    void sound() {
        System.out.println("Generic animal sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Meow");
    }
}

class Testpolymorphism {
    public static void main(String[] args) {
        Animal a;           // Parent reference

        a = new Dog();      // Dog object
        a.sound();          // Output: Bark

        a = new Cat();      // Cat object
        a.sound();          // Output: Meow
    }
}

