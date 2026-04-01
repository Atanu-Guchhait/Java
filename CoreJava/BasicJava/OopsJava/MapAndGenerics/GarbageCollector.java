package OopsJava.MapAndGenerics;

import java.util.*;
class Employee
{
    String name;
    int ID;

    Employee(String name, int ID)
    {
        this.name = name;
        this.ID = ID;
    }
    public String toString()
    {
        return ID + "";
    }
    @Override
    public void finalize()
    {
        System.out.println("Clean up work by gurbage collector before deallocating memory from heap");
    }
}
class Garbage
{
    public static void main(String []args)
    {
        Employee em = new Employee("Atanu", 223);

        // Hashmap dominate Gurbage collector
        //HashMap hm = new HashMap();
        WeakHashMap hm = new WeakHashMap();

        hm.put(em,"Atanu");
        System.out.println(hm);
        em = null; // Eligible for Gurbage Collector
        System.out.println(hm);

        System.gc(); // Invoking Gurbage collector , it internally calls finalize method
        System.out.println("LAst Line");
    }
}