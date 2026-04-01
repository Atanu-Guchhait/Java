package DataStructure.Hashing;
import java.util.*;

public class typesOfHashMap 
{
    public static void main(String[] args) 
    {
        HashMap<Integer,String> hm = new HashMap<>();
        hm.put(2, "Kuchu");
        hm.put(4, "cse");
        hm.put(1,"Atanu");
        hm.put(3,"Maa");
        

        System.out.println("HashMap look like this : " + hm);

        LinkedHashMap<Integer,String> lhm = new LinkedHashMap<>();
        lhm.put(1,"MAa");
        lhm.put(4,"Kuchu");
        lhm.put(10,"Atanu");
        System.out.println("Linked HashMap Look like  : "+ lhm);


        TreeMap<Integer, String> tm = new TreeMap<>();
        tm.put(2, "Kuchu");
        tm.put(4, "cse");
        tm.put(1, "Atanu");
        tm.put(3, "Maa");

        System.out.println("HashMap look like this : " + tm);

        
    }
}
