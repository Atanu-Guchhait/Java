package DataStructure.NumberSystem;
import java.util.Scanner;
//&& || >> <<
public class NumberSystem1
{
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        int number = 5;
        int fact = 1;

        while(number>=1)
        {
            fact*= number;
            number--;
        }
        System.out.println(fact);
        
    }
}
