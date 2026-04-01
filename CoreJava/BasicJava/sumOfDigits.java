import java.util.Scanner;

public class sumOfDigits {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int number = obj.nextInt();

        int n,sum=0;
        while(number!=0){
            n=number%10;
            sum+=n;
            number/=10;
        }

        System.out.println("Sum of digits of numbe is "+ sum);
    }   
}
