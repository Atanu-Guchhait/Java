import java.util.Scanner;

public class largestOf3Numbers {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter the value of a :");
        int a = obj.nextInt();

        System.out.print("Enter the value of b :");
        int b = obj.nextInt();

        System.out.print("Enter the value of c :");
        int c = obj.nextInt();

        if(a>b && b>c){
            System.out.println("Largest number is "+a);
        }else if(b>a && a>c){
            System.out.println("Largest number is "+b); 
        }else{
            System.out.println("Largest number is "+c);
        }


    }
}
