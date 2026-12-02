public class App3 {

    public static void main(String[] args){
        Animal a = new Animal();
        a.sound();

        Animal ac = new Cat("meow");
        ac.sound();

        Animal ad = new Dog("barking");
        ad.sound();

    }
}

class Animal{
    public void sound(){
        IO.println("Animals make sound ");
    }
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
