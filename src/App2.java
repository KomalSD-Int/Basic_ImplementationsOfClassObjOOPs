public class App2 {

    public static void main(String[] args){
        Vehicle2 v = new Vehicle2();
        v.move();

        Vehicle2 vc = new Car2();
        vc.move();

        Vehicle2 vb = new Bike();
        vb.move();

        Vehicle2 vt = new Truck2();
        vt.move();
    }
}

class Vehicle2{
    public void move(){
        IO.println("Vehicle is moving");
    }
}

class Car2 extends Vehicle2{
    @Override
    public void move(){
        IO.println("Car is moving");
    }
}

class Bike extends Vehicle2{
    @Override
    public void move(){
        IO.println("Bike is moving");
    }
}

class Truck2 extends Vehicle2{
    @Override
    public void move(){
        IO.println("Truck is moving");
    }
}
