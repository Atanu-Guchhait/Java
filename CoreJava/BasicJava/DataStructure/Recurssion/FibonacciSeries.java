package DataStructure.Recurssion;
import java.util.Scanner;
// Recursssion > use stack space

//  time complexiety 0(2^n)
// space complexiety 0(n)
public class FibonacciSeries
{
    public static int Fibonacci(int n)
    
    {
        
        if(n==0 || n==1)
        {
            return n;
        }
        else
        {
            return Fibonacci(n-1) + Fibonacci(n-2);
        }   
    }
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number in fibonacci series : ");
        int n = sc.nextInt();
        int res = Fibonacci(n);
        System.out.println("Value of n'th possition is " + res);


        


    }
}
