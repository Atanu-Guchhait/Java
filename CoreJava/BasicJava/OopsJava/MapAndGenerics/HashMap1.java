package OopsJava.MapAndGenerics;
import java.util.*;
import java.util.Map.Entry;


class Student
{
    private String name;
    private int age;
    private String city;

    Student(String name, int age, String city)
    {
        this.name = name;
        this.age = age;
        this.city = city;

    }
    public String toString()
    {
        return name + " " + age +" " + city;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }


}

public class HashMap1 
{
    public static void main(String[] args) 
    {
        HashMap hm = new HashMap();
        Student st1 = new Student("Atanu", 19, "Kolkata");
        Student st2 = new Student("Kuchu", 18, "Medinipur");
        Student st3 = new Student("Maa", 45, "NarayanGarh");

        hm.put(1,st1);
        hm.put(2,st2);
        hm.put(3,st3);

        System.out.println(hm);
        System.out.println(hm.values());
        System.out.println(hm.keySet());
        System.out.println(hm.entrySet());
        Set s = hm.entrySet();
        Iterator itr = s.iterator();

        while (itr.hasNext()) {
            // System.out.println(itr2.next());
            Map.Entry val = (Entry) itr.next();
            System.out.println(val.getKey() + " : " + val.getValue());
        }
    }

  
}
