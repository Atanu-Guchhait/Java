package OopsJava.GeeksForGeeksException;
import java.util.Arrays;
import java.util.Scanner;

public class Print2DArray {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter no of rows : ");
        int row = obj.nextInt();

        System.out.println("Enter no of columns : ");
        int column = obj.nextInt();

        int arr[][] = new int[row][column];
        for(int i=0;i<row;i++)
        {
            for(int j=0;j<column;j++)
            {
                arr[i][j]=obj.nextInt();
            }
        }

        for(int r[] : arr)
        {
            System.out.println(Arrays.toString(r));
        }

    }
}
