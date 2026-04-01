package OopsJava.MapAndGenerics;

import java.util.*;

public class CollectionsClass {
    public static void main(String[] args) {
        ArrayList<Integer> al1 = new ArrayList<Integer>();
        al1.add(30);
        al1.add(40);
        al1.add(10);
        al1.add(20);

        System.out.println("Before sorting: " + al1);

        Collections.sort(al1);

        System.out.println("After sorting: " + al1);

        ArrayList<String> al2 = new ArrayList<String>();
        al2.add("Kuchu");
        al2.add("Maa");
        al2.add("Atanu");
        System.out.println(al2);

        Collections.sort(al2);
        System.out.println(al2);


        ArrayList<Integer> al3 = new ArrayList<Integer>();
        al3.add(10);
        al3.add(20);
        al3.add(30);
        al3.add(40);
        al3.add(50);

        // int index = Collections.binarySearch(al3, 10);
        // System.out.println("Index is  : " + index);

        Collections.rotate(al3,2);
        System.out.println(al3); // start from rotate index

        Collections.shuffle(al3);
        System.out.println(al3);

        int frequency = Collections.frequency(al3,  40);
        System.out.println(frequency);

    }
}
