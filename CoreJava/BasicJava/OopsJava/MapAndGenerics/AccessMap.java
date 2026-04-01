// package OopsJava.MapAndGenerics;
// import java.util.*;
// import java.util.Map.Entry;

// public class AccessMap
// {
//     public static void main(String []args)
//     {
//         Map mp = new HashMap();
//         mp.put(1,"Atanu");
//         mp.put(2,"Kuchu");
//         mp.put(3,"Maa");

//         System.out.println(mp);

//         System.out.println(mp.keySet());
//         System.out.println(mp.values());
//         System.out.println(mp.get(1)); // single value access

//         Set s = mp.keySet();
//         Iterator itr = s.iterator();

//         while(itr.hasNext())
//         {
//             //System.out.println(itr.next());
//             Integer key = (Integer)itr.next(); // Downcast for stote
//             System.out.println(key);
//         }

//         Collection c = mp.values();
//         Iterator itr1 = c.iterator();

//         while(itr1.hasNext())
//         {
//             //System.out.println(itr1.next());
//             String str = (String)itr1.next();
//             System.out.println(str);
//         }

//         System.out.println(mp.entrySet());
//         Set es = mp.entrySet();
//         Iterator itr2 = es.iterator();

//         while(itr2.hasNext())
//         {
//             //System.out.println(itr2.next());
//             Map.Entry val = (Entry) itr2.next();
//             System.out.println(val.getKey() + " : " + val.getValue());
//         }
//     }
// }
