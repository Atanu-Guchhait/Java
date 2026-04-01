package DataStructure.Hashing;
import java.util.*;
// Time complexiety 0(n)
// Space complexiety 0(n)

public class nonRepeatingChar1 
{
    public static void Function(String str)
    {
        Hashtable<Character,Integer> ht = new Hashtable<>();
        for(int i=0;i<str.length();i++)
        {
            if(ht.containsKey(str.charAt(i)))
            {
                ht.put(str.charAt(i),ht.get(str.charAt(i))+1);
            }
            else
            {
                ht.put(str.charAt(i),1);
            }
        }

        int result = -1;
        for(int i=0;i<str.length();i++)
        {
            if(ht.get(str.charAt(i))==1)
            {
                System.out.println(i);
                result = 1;
                break;
            }
        }

        if(result==-1)
        {
            System.out.println("Every element repeated");
        }
         

    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string : ");
        String str = sc.next();
        Function(str);


    }
}
