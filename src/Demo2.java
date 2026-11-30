public class Demo2 {
    public static void main(String[] args){
        int x= 20;
        int y=20;

        IO.println(x == y); //true


        Integer a = 100;
        Integer b = 100;
        IO.println(a == b); //true .... why?  --->because java converts the primitive type using Integer.valueOf(100) and store in CACHE
                            // Java caches Integer objects between -128 and 127 (inclusive

        Integer c = 20000;
        Integer d = 20000;
        IO.println(c == d);
        IO.println(a.equals(b));

    }
}

//Integer x= 200; // Integer y= 200;
//Integer x = Integer.valueOf(200);// This is done internally
//        ↓
//    x= new Integer(200); Internally
//
//   x   -------->  200      ( == )
//   y   -------->  200         ↓
//  stack          heap       It compares Refernces not values
//   ->stores reference
//
// If we do x.intValue() == y.intValue(); -->true
//as now we are comparing the values stored in those reference address