import java.util.Scanner;

public class noOfEvenOdd {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a number : ");
        int number = obj.nextInt();

        int n,countOdd=0,countEven=0;

        while(number!=0){
            n=number%10;
            if(n%2==0){
                countEven++;
            }else{
                countOdd++;
            }
            number/=10;
        }
        System.out.println("No of Odd digits : "+countOdd);
        System.out.println("No of Even digits : "+countEven);



    }
}
