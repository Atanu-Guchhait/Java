import java.util.Scanner;

public class mulFloatNo {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a number : ");
        float no1 = obj.nextFloat();

        System.out.print("Enter another number : ");
        float no2 = obj.nextFloat();

        float mul = no1 * no2;

        System.out.println("Result is " + mul);

    }
}
