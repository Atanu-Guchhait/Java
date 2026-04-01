package DataStructure;
import java.util.Scanner;

public class PrefixSumArrayBruteApproach {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter no of Rows : ");
        int m = obj.nextInt();

        System.out.println("Enter no of Columns : ");
        int n = obj.nextInt();

        int arr[][] = new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
              arr[i][j]=obj.nextInt();
            }
        }

       
        System.out.println("Enter row1 : ");
        int r1 = obj.nextInt();
        System.out.println("Enter column1 : ");
        int c1 = obj.nextInt();

        System.out.println("Enter row2 : ");
        int r2 = obj.nextInt();
        System.out.println("Enter column2 : ");
        int c2 = obj.nextInt();

      

        int sum = 0;
        
        for(int i=r1;i<=r2;i++){
            for(int j=c1;j<=c2;j++){
                sum+=arr[i][j];
            }
        }
        System.out.println("Summation of this Rectangle is "+sum);


    }
}
