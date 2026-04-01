package DataStructure.Hashing;
import java.util.*;

public class Hashing
{
    public static void main(String[] args) 
    {
        HashMap<Integer,String> hm = new HashMap<Integer,String>();
        hm.put(1,"Atanu");
        hm.put(4,"Kuchu");
        hm.put(7,"Maa");

        // Functonality of put function
        System.out.print("Key-Values pairs are : " + hm);


        // Functionality of get function
        System.out.println("Value in HAshindex is " + hm.get(1));

        // Functionality of containskey 
        System.out.println(hm.containsKey(2));

        // Functionality of remove function
        System.out.println(hm.remove(1));
        System.out.println(hm.remove(7,"Maa"));
        System.out.println(hm);
        
        for(Map.Entry<Integer,String> e : hm.entrySet())
        {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
