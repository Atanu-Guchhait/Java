import java.util.Scanner;

public class getCharFromStr {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter the string index to show char :");
        int index = obj.nextInt();

        String str = "Atanu";
        char ch =  str.charAt(index);

        System.out.print("Char is " + ch);
    }   
}
