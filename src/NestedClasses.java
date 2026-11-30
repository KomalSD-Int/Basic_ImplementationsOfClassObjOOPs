// static nested
// Inner class
// Local class
// Anonymous class

public class NestedClasses {
    public static void main(String[] args){
        // we need to make the outer class object
        // 1.To access non-static outer class members

        // for static nested class

        Outer outer= new Outer();
        Outer.Inner in = new Outer.Inner(outer);
        //in.fun(outer);
        in.fun();

        // for non-static nested class

        // to make the object of inner class we have to let the jvm know
        // where does the inner belongs
        Outer1 outer1 = new Outer1();
        Outer1.Inner1 inner = outer1.new Inner1();

        // we can also write the same as
           // This can only be done when we don't need any outer class members
        //Outer.Inner inner = new Outer().new Inner();

        inner.fun();
        inner.fun2();
        // or
        Outer1.Inner1.fun2();
    }
}

//static nested class  ___________________________________ **

class Outer{

    static int x =4; //Does not belong to object it belongs to class
    int y=20;

    static class Inner{
        // associated with outer class so to access this inner class so we don't need outer class's object
        // can only call static members of the outer class

        //*
        Outer outer;
        Inner(Outer outer){
            this.outer =outer;
        }

        //

        //void fun(Outer outer) {
            // taking the reference of outer class
        void fun() {
            System.out.println(x);
            System.out.println(outer.y);
            // --- Cannot access the  value of y without making object of outer class
        }
    }
}


// use cases
// 1. as helper class for any outer class
// 2. Builder design pattern
// 3. If you want to have static methods inside a nested class
// Request/Response DTO



// Inner class  ___________________________________ **

class Outer1 {

    int x =10;

    class Inner1{

        int x=23; // on runtime x = 23 not 10 why ?
        //because inner class gives priority to inner class when variable is same

        // to access the outer variable we do

        // since inner class is not static it needs to have the object of outer class
        void fun(){
            IO.println("HI from Inner class func");

            IO.println(x);
            IO.println(Outer1.this.x);
            //how does this work  --- compiler does it by own
            // reference to outer class by Outer outer;
        }

        static void fun2(){

            IO.println("I am static func in inner class");
        }

    }
}





// ****** Upto Java 16 we were did not have static methods in inner class