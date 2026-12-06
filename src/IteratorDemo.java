
import java.util.*;

public class IteratorDemo {

    public static void main(String[] args){
        //Collection<Integer> c= new TreeSet<>();
        List<Integer> lst = new LinkedList<>();
        lst.add(10);
        lst.add(20);

        Iterator<Integer> it = lst.iterator();

        while(it.hasNext()){
            IO.println(it.next()+" ");
        }
    }
}
