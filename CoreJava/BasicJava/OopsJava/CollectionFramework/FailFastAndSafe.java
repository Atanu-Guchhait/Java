package OopsJava.CollectionFramework;
import java.util.*;
import java.util.concurrent.*;
// Concurrent Modiffication > Modify or add data in the time of Accessing
public class FailFastAndSafe 
{
    public static void main(String[] args) 
    {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);

        // Infinite loop for concurrent Modiffication

        // for(int i=0;i<al.size();i++)
        // {
        //     System.out.println(al.get(i));
            
        // }

        // FAIL FAST    
        Iterator it = al.iterator();

        while(it.hasNext())
        {
            System.out.println(it.next());
        }

        // FAIL SAFE
        CopyOnWriteArrayList al1 = new CopyOnWriteArrayList();
        al1.add(10);
        al1.add(20);
        al1.add(30);
        al1.add(40);

        Iterator it1 = al1.iterator();

        while(it1.hasNext())
        {
            System.out.println(it1.next());
            al1.add(1000);
        }

        System.out.println(al1);

    }    
}
