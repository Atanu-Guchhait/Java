package DataStructure.Recurssion;
import java.util.Scanner;;
// Space complexiety 0(n)
// Time complexiety 0(n)  because it depends on b
public class PowerNumber
{
    public static int PowerCal( int a,int b)
    {
     if(b==1)
     {
        return a;
     }
    //  else
    //  {
    //     return a * PowerCal(a, (b-1));
    //  }
    else
    {
        int res =  PowerCal(a, b/2);   // Time complexiety 0(logn)
        int final_res = res*res;

        if(b%2!=0)
        {
            return a * final_res;
        }
        else
        {
            return final_res;
        }
    }
      
    }
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
       

        System.out.println("Enter value of a :");
        int a = sc.nextInt();
       

        System.out.println("Enter value of a : ");
        int b = sc.nextInt();
        int res = PowerCal(a,b);

        System.out.println("Power is : " + res);

    }
}
