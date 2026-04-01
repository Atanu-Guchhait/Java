package OopsJava.MapAndGenerics;
import java.util.*;

public class Generics1 
{
    public static void main(String []args)
    {
        String arr[] = new String[3];
        arr[0] = "Atanu";
        arr[1] = "Kuchu";
        //arr[2] = 10; CE

        String str1 = arr[0];
        String str2 = arr[1];

        ArrayList<String> al = new ArrayList<String>(); // Typesafety achieves Using Generics
        al.add("Atanu");
        al.add("Kuchu");
        //al.add(10);

        String s1 = (String)al.get(0);
        String s2 = (String) al.get(1);
      //  String s3 = (String) al.get(2); // ClassCastException
        System.out.println(al);
        

    }
}
