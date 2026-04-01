package DataStructure.Recurssion;

import java.util.Scanner;


public class printXN2 
{
    public static int printXN(int x,int n)
    {
       if(n==0)
       {
            return 1;
       }

       if(x==0)
       {
            return 1;
       }

       // if n is even

       if(n%2==0)
       {
        return printXN(x, n/2) * printXN(x, n/2);
       }
       else
       {
           return printXN(x, n / 2) * printXN(x, n / 2) * x;
       }


    }
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter value of X : ");
        int x = sc.nextInt();

        System.out.println("Enter value of n : ");
        int n = sc.nextInt();

        System.out.println(printXN(x, n));

    }
}
