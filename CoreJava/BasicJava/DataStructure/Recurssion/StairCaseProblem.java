package DataStructure.Recurssion;
import java.util.Scanner;

import javax.xml.transform.Source;

//  time complexiety 0(2^n)
// space complexiety 0(n)
public class StairCaseProblem 
{
    public static int NoOfSteps(int n)
    {
        int res;
        if(n<=1) 
        {
            return n;
        }
        else
        {
             res =  NoOfSteps(n-1) + NoOfSteps(n-2);   
        }
        return res;

    }
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Stairs : ");
        int n = sc.nextInt(); 

        System.out.println("No of steps Required " + NoOfSteps(n+1));
    }
}
