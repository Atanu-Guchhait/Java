import java.util.Scanner;



public class addBinaryStr {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter Binary string 1 : ");
        String str1 = obj.next();

        System.out.println("Enter Binary string 2 : ");
        String str2 = obj.next();

       int num1 = Integer.parseInt(str1, 2);
       int num2 = Integer.parseInt(str2, 2);


        int sum = num1 + num2;
        
        String result = Integer.toBinaryString(sum);

        System.out.println("Result is  " + result);



    }
}
