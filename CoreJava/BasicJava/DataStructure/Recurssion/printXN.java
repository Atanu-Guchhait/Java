package DataStructure.Recurssion;

import java.util.Scanner;

public class printXN 
{
    public static int printXn(int x,int n)
    {
        
        if(n==0)
        {
            return 1;
        }
        int res = x * printXn(x, n-1);

        return res;

    }
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value of x : ");
        int x = sc.nextInt();  

        System.out.println("Enter n : ");
        int n = sc.nextInt();

      

        System.out.println(printXn(x, n));




    }
}
