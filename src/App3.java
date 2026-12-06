public class App3 {

    public static void main(String[] args) {

        // Storing different Animal objects in an array with descriptive naming
        Animal[] farmAnimals = new Animal[]{
                new Cat("Whiskers"),
                new Dog("Buddy"),

        };

        // Iterating over the array polymorphically with null safety checks
        for (Animal animal : farmAnimals) {

                animal.sound();
                System.out.println("-------------------");

        }
    }
}

abstract class Animal{
    public abstract void sound();
}

class Cat extends Animal{

    public String animalSound;
    Cat(String animalSound){
        this.animalSound= animalSound;
    }
    @Override
    public void sound(){
        IO.println(" Cat says " + animalSound);
    }
}

class Dog extends Animal{

    public String animalSound;
    Dog(String animalSound){
        this.animalSound= animalSound;
    }
    @Override
    public void sound(){
        IO.println(" Dog is " + animalSound);
    }
}
