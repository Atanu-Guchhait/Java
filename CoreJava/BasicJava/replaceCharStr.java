import java.util.Scanner;

public class replaceCharStr {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter index to replace : ");
        int index = obj.nextInt();
        String str = "Atanu";

        char ch = str.charAt(index);

        str=str.replace(ch,'a');
        System.out.print(str);


    }
}
