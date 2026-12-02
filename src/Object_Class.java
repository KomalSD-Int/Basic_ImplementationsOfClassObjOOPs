class Student {

    int id;
    String name;

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public String toString(){
        return ("Id : " + id +" Name : "+name);
    }
}

public class Object_Class {
    public static void main(String[] args) {

        Student s1 = new Student(101, "Komal");
        Student s2 = new Student(101, "Komal");
        IO.println(s1.name.equals(s2.name) );
        IO.println(s1.name == s2.name);

        System.out.println(s1);

        System.out.println(s1.toString());   // inherited from Object
        System.out.println(s1.hashCode());   // inherited from Object
        System.out.println(s1.getClass());   // inherited from Object
    }
}