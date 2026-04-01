import java.util.Scanner;

public class rightTriangle {
    public static void main(String []args){
        Scanner obj  = new Scanner(System.in);

        System.out.print("Enter number of rows :");
        int number = obj.nextInt();

        for(int i=1;i<=number;i++){
            System.out.println('*');
        }
    }
}
