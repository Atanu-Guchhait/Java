package OopsJava.CollectionFramework;
import java.util.*;

public class ArrayList1 {
    public static void main(String []args)
    {
        ArrayList al = new ArrayList();
        List al1 = new ArrayList();

        al.add("Kuchu");
        al.add('M');
        al.add(100);

        System.out.println(al.contains(100));
        int index = al.indexOf('M');
        System.out.println(index);
        System.out.println(al.size());
        al.ensureCapacity(10);
        al.trimToSize();
        System.out.println(al.size());
        al.clear();
        System.out.println(al);
    }
}
