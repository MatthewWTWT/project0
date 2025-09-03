
class Animal {
    void speak() {
        System.out.println("The animal makes a sound.");
    }
}

class Dog extends Animal {
    @Override
    void speak() {
        System.out.println("The dog goes bark.");
    }
}

class Cat extends Animal {
    @Override
    void speak() {
        System.out.println("The cat goes meow.");
    }
}

public class project0 {
    static void makeAnimalSpeak(Animal a) {
        a.speak();
    }

    public static void main(String[] args) {
        Animal myDog = new Dog();
        Animal myCat = new Cat();

        makeAnimalSpeak(myDog); 
        makeAnimalSpeak(myCat); 
    }
}

