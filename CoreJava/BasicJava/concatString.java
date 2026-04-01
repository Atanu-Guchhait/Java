import java.util.Scanner;

public class concatString {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter first string : ");
        String no1 = obj.next();

        System.out.print("Enter another string : ");
        String no2 = obj.next();

        String no3 = no1.concat(no2);

        System.out.println(no3);

        // System.out.print("Enter first string : ");
        // StringBuilder str1 = new StringBuilder(obj.next());

        // System.out.print("Enter another string : ");
        // StringBuilder str2 = new StringBuilder(obj.next());

        // StringBuilder str3 = new StringBuilder(str1.append(str2));

        // System.out.print(str3);


        
        

    }
}
