package OopsJava.MapAndGenerics;
import java.util.*;

class Gen<Atanu>
{
    Atanu obj;

    public Gen(Atanu obj)
    {
        this.obj = obj;
    }

    void Display()
    {
        System.out.println("The type of data is " + obj.getClass().getName());
    }
    public Atanu getObj()
    {
        return obj;
    }
}
public class Generics3
{
    public static void main(String []args)
    {
        Gen<Integer> g = new Gen<Integer>(10);
        g.Display();
        System.out.println(g.getObj());

        System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");

        Gen<String> g1 = new Gen<String>("Kuchu");
        g1.Display();
        System.out.println(g1.getObj());


    //     ArrayList<String> al1 = new ArrayList<String>();
    //     ArrayList<Integer> al2 = new ArrayList<Integer>();
    //    // ArrayList<int> al3 = new ArrayList<int>(); // CE
    //    // ArrayList<Object> al4 = new ArrayList<String>(); CE
    //     //ArrayList<Object> al5 = new ArrayList<Integer>(); CE
    //     ArrayList<String> al6 = new ArrayList<String>();
    //     List<String> al7 = new ArrayList<String>();

    }
}
