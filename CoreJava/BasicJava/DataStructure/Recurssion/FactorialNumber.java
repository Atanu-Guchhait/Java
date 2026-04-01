package DataStructure.Recurssion;
import java.util.Scanner;
// Space complexity 0(n)
// Time complexiety 0(n)
public class FactorialNumber 
{
    public static int Fact(int number)
    {
        int result;
        if(number<=1)
        {
            return 1;
        }
        else{
            result = number * Fact(number - 1);
        }
        return result;
    }
    
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int number = sc.nextInt();

        int res = Fact(number);
        System.out.println("Factorial of the number is : " + res);

        
    }
}
