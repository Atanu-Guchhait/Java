package OopsJava.CollectionFramework;
import java.util.*;
// Follow Binary search Tree - Inorder Traversal
// Duplicate not allowed
import java.util.*;

class Treeset {
    public static void main(String[] args) {
        TreeSet ts = new TreeSet();
        ts.add(100);
        ts.add(20);
        ts.add(0);
        ts.add(50);
        ts.add(900);
        System.out.println(ts);

        System.out.println(ts.higher(50));
        System.out.println(ts.lower(50));


        // if the value is not present then only it works, otherwise it Display the same value
        System.out.println(ts.ceiling(23));
        System.out.println(ts.floor(23));

        
    }
}
