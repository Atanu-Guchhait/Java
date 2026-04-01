package DataStructure.BackTarcking;
import java.util.Scanner;

public class TilingProblem 
{
    public static int getWay(int n)
    {
        if(n<=3)
        {
            return n;
        }
        else
        {
            return getWay(n-1) + getWay(n-2);
        }
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of Tiles : ");
        int n = sc.nextInt();

        System.out.println("Total no of way : " + getWay(n));

    }
}
