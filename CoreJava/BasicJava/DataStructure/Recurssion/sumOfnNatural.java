package DataStructure.Recurssion;

import java.util.Scanner;

public class sumOfnNatural 
{
    public static int sumOfN(int number)
    {

        if(number==0)
        {
            return 0;
        }

        int sum = number + sumOfN(number-1);
        return sum;
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number : ");
        int number = sc.nextInt();

      System.out.println(sumOfN(number));


    }
}
