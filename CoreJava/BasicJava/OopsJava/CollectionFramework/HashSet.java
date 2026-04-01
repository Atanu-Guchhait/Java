package OopsJava.CollectionFramework;
import java.util.*;
// Duplicate not allowed
// order not maintainn
// Default 16 location
// Loadfactor 75% || 0.75
class Hashset 
{
    public static void main(String []args)
    {
        HashSet hs = new HashSet();
        hs.add(10);
        hs.add(40);
        hs.add(30);
        hs.add(20);
       
        System.out.println(hs); // Follow hasing algo


        LinkedHashSet lhs = new LinkedHashSet();
        lhs.add(100);
        lhs.add(1001);
        lhs.add(1002);
        lhs.add(1003);
        System.out.println(lhs);

    }
}
