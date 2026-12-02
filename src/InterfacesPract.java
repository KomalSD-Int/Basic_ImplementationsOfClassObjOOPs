public class InterfacesPract {
    public static void main(String[] args){

        MathConstant r1 = new Random();
        r1.fun();

        IO.println(MathConstant.PI_VALUE);

        Vehicle v = new Truck();
        v.window(); // this will call the interface's method as it is not overridden
                  // if we override the method in the child class that implemented the interface it will give the child class response

        //Vehicle.brakes(); // since it is static method in an interface we can directly call the Interface_name.methodName
        v.start();


        D d = new D();
        d.fun();
        Z z = new Z();
        z.fun();
    }
}

interface Car{
    void drive();
}

// class Thar implements Card{
//public void drive();
//}
abstract class Thar implements Car{
    abstract public void drive(); // if we think that we will not define the method in class and will
        // and child class that extends it will define we make the method and the class as abstract *****

}

class BlackThar extends Thar{
    @Override
    public  void drive(){

    }
}


// variables inside interface

interface MathConstant {
    double PI_VALUE =3.14; // by default public static final
    int value = 10;

    void fun(); //If the reference is an interface type then all the methods in the class
    // that implements it must be defined in the interface class.
}
class Random implements  MathConstant{
    @Override
    public void fun(){
        IO.println(PI_VALUE);
    }
}

// ======================================================================
//                         ***********************
//=======================================================================

// After Java 8  --> Default methods, static methods *description below

// _____________________________________________________

// After Java 9  --> private methods  >>> since it is not accessible outside interface only the methods inside interface can access it.


interface Vehicle {
    void drive(); // by default, it's public abstract
    default void window(){
        System.out.println("Vehicle has windows ");
    }
    default void start(){
        IO.println("Vehicle starts using accelerates");
        accelerate();
    }
    static void brakes(){
        IO.println("Vehicle is applying brakes");
    }

    private void accelerate(){
        IO.println("Vehicle is accelerating");
    }
}

class Truck implements Vehicle{
    @Override
    public void drive(){

    }
}

// Diamond problem solved

interface A{
    void fun();
}
interface B extends A{
    default void fun(){
        IO.println("I am A_B");
    }
}
interface C extends A{
    default void fun(){
        IO.println("I am A_C");
    }
}

class D implements B,C {
    @Override
//    public void fun(){
//        IO.println("Hello I am D implementing method fun from A,B,C interface ");
//    }
    // If we actually want the default method content of interface B or C then :
    public void fun(){
        B.super.fun();  // ******* IMPORTANT while overriding we call the default method of B using super keyword
    }
}



//  ------- >>>>>> JAVA RESOLUTION PRIORITY RULE <<<<<< --------

interface X{
    default void fun(){
        IO.println("I am X interface");
    }
}
class Y {
    public void fun(){
        IO.println("I am Class Y");
    }
}

class Z extends Y implements X {
    // Now whose fun will be called
    // Priority ---> class 's fun() will be called

    // If we want the interface then we specically need to override
    // and tell to call X.super.fun(); inside fun method in class Z
    @Override
    public void fun(){
        X.super.fun();
    }
}






//Role of ---- Default Methods ---- in Java 8:
//
//Zero Impact on Legacy Implementations: Pre-existing classes implementing an interface are not required to provide concrete implementations for newly added interface methods; they automatically inherit the fallback default behavior.
//Preservation of Backward Compatibility: Prevents compile-time failures when core libraries (like the Collections Framework) are updated.
//Flexibility for Future Development: New or updated classes can inherit default features or override them with optimized implementations tailored to their specific data structures.



//  1. Why were ---- Static Methods---- added to Interfaces?
//Purpose: To group related utility and factory methods directly inside the interface.
//Before Java 8: Developers had to create separate, clunky helper classes (e.g., Collections or Paths) just to hold static utility methods.
//After Java 8: Helper methods live right inside the interface where they belong (e.g., Stream.of(...), List.of(...)).
//  2. Backward Compatibility
//Adding a static method to an existing interface does not break backward compatibility or cause compilation errors in older classes.
//  3. Key Rules & Behaviors of Interface Static Methods:
//They are Concrete: They must have a method body (implementation), unlike abstract methods.
//Not Inherited: Implementing classes do not inherit interface static methods.
//Cannot be Overridden: Classes cannot override static methods (trying to define one with the same name just "hides" it, keeping them totally separate).
//How to Call Them: You must call them using the Interface name, never via a class name or an object instance.
//Syntax: InterfaceName.methodName()

