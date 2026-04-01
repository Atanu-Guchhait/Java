package ApnaCollege;

import java.util.Scanner;

class Demo
{
    
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);

        int a = 0;
        int b = 1;

        System.out.println("Enter number of terms : ");
        int num = sc.nextInt();

        System.out.print(a + " ");
        System.out.print(b + " ");
        for(int i=2;i<num;i++)
        {
            int c = a+b;
            System.out.print(a+b + " ");
            a = b;
            b = c;
           
           
            
        }


    }
}
