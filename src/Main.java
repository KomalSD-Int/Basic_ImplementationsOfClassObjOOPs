

// If the template generated this style, you can use it directly:
void main() {
    IO.println("Hello and welcome!");

    for (int i = 1; i <= 5; i++) {
        IO.println("i = " + i);
    }

    A a = new B();
    a.fun();
}

// Static behaviour
//Static  ---> they belong to the class and not to the objects
//private  methods cant be overridden
//final method cannot be overridden

//Fields / variables they cannot be overridden

class A {
    static void fun() {
        IO.println("Hello I am A");
    }
}

class B extends A {
    static void fun() {
        IO.println("Hello I am B");
    }
}