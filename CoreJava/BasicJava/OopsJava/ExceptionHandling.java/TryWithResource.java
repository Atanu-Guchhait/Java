import java.util.InputMismatchException;
import java.util.Scanner;

public class TryWithResource {
    public static void main(String[] args) {
        int num =0;
        try(Scanner obj = new Scanner(System.in)){
            num = obj.nextInt();
        }
        catch(InputMismatchException e){
            System.out.println("Input must be Integer ");
        }
        

    }
}


