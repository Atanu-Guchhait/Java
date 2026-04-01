import java.util.Scanner;

public class countDigit {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int number = obj.nextInt();

        int n,count=0;
        

        while(number!=0){
            number/=10;
            count++;
        }

        System.out.print("Total no of Digits is " + count);
    }
}
