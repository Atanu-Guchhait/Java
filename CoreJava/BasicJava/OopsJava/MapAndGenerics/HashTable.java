package OopsJava.MapAndGenerics;
import java.util.*;
// Load factor 0.75
// Default location 11
//  This is synchronized
// null value not allowed
public class HashTable
{
    public static void main(String []args)
    {
       Hashtable ht = new Hashtable();
       ht.put(1,"Atanu");
      // ht.put(2,"Kuchu");
       ht.put(3,"Maa");
       System.out.println(ht);
       ht.putIfAbsent(2,"Kuchu");
       System.out.println(ht);

       // Order of Preservation not match
       // Data store in sorted Order(Descending Order)
       
        
    }


}
