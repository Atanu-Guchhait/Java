import java.util.Scanner;

public class primeOrNot {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a number  : ");
        int number = obj.nextInt();
        if(number==2){
            System.out.print("Number is prime");
        }

        for(int i=2;i<number;i++){
            if(number%i==0){
                System.out.print("Number is not prime");
                break;
            }else{
                System.out.print("Number is prime");
                break;
            }
        }
    }
}
