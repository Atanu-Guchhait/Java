import java.util.Scanner;

public class swapNumber{
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter first number : ");
        int a = obj.nextInt();

        System.out.print("Enter second number : ");
        int b = obj.nextInt();

        // int temp = a;
        // a=b;                   // Using third variable
        // b=temp;

        a=a+b;
        b=a-b;                   //without using third variable
        a=a-b;

        System.out.println("After swapping first number will be " + a);
        System.out.println("After swapping Second number will be " + b);


    }
}

