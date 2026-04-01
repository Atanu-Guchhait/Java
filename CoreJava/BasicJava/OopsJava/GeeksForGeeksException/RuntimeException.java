package OopsJava.GeeksForGeeksException;
import java.util.Scanner;

public class RuntimeException {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number : ");
        int number1 = sc.nextInt();

        System.out.println("Enter second number :");
        int number2 = sc.nextInt();
        
        int arr[] = {12,23,45,77};
        String str = null;
        String str1 = "Atanu";


        try{
            if(number2<0){
                ArithmeticException a = new ArithmeticException();
                throw a;
            }
            int result =  number1/number2;
            System.out.println("Result is " + result);
            System.out.println(arr[5]);
            System.out.println(str1.charAt(10));
            int res = number1/str.length();
        }

        catch(ArithmeticException e){
            System.out.println("Not a Valid number");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println(arr[arr.length-1]);
        }
        catch(NullPointerException e){
            System.out.println("Check The Error");
        }
        catch(StringIndexOutOfBoundsException e){
            System.out.println("String index exists it limit");
        }

        finally{
            sc.close();
        }


     

    }
}
