package OopsJava.MapAndGenerics;
import java.util.*;
class Student
{
    private String name;
    private int ID;
}

class Employee
{
    private String name;
    private int ID;
}
public class Generics2 
{
    public static void main(String[] args)
    {
        Student st1 = new Student();
        Student st2 = new Student();
        Employee em = new Employee();

        ArrayList<Student> al = new ArrayList<Student>();
        al.add(st1);
        al.add(st2);
        //al.add(em);

    }
}
