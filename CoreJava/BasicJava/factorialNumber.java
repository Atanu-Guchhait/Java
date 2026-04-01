import java.util.Scanner;

public class factorialNumber {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int number = obj.nextInt();

        int fact=1;

        for(int i=number;i>0;i--){
            fact*=i;
        }
        System.out.print("Factorial of number is "+fact);
    }
}
