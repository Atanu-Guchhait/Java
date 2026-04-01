package OopsJava.CollectionFramework;
import java.util.*;
import java.util.concurrent.*;

class Iterator1
{
    public static void main(String []args)
    {
        ArrayList al = new ArrayList();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);


        // For Loop
        // for(int i=0;i<al.size();i++)
        // {
        //     System.out.println(al.get(i));
        // }

        // For Each Loop
        // for(Object o : al)
        // {
        //     System.out.println(o);
        // }

         Iterator itr = al.iterator();
         while(itr.hasNext())
         {
            System.out.println(itr.next());
         }

         ListIterator litr = al.listIterator(al.size());
         while(litr.hasPrevious())
         {
            System.out.println(litr.previous());
         }
    }

    
}