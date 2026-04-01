package DataStructure;

import java.util.Scanner;
import java.util.Arrays;

class PrefixSumOptimizeApproach{

    public static int Cal(int arr[][],int r1,int r2,int c1,int c2){
        int sum=0,upBound=0,leftBound=0,repeatedRegion=0,result=0;

        sum = arr[r2][c2];
        upBound = (r2>0) ? arr[r2-1][c2] : 0;
        leftBound = (c2>0) ? arr[r2][c2-1] : 0;
        repeatedRegion = (r1>0 && c1>0) ? arr[r1-1][c1-1] : 0;

        result = sum - leftBound - upBound + repeatedRegion;
        return result;
    }

    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter no of rows : ");
        int m = obj.nextInt();

        System.out.println("Enter no of columns : ");
        int n = obj.nextInt();
        int arr[][]= new int[m][n];

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j] = obj.nextInt();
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


       

        for(int i=0;i<m;i++){
            for(int j=1;j<n;j++){
                arr[i][j]=arr[i][j]+arr[i][j-1];
            }
        }
        for(int row[]:arr){
            System.out.println(Arrays.toString(row));
        }
        System.out.println(">>>>>>>>>>");
        for(int i=1;i<m;i++){
            for(int j=0;j<n;j++){
                arr[i][j]=arr[i][j]+arr[i-1][j];
            }
        }
        for (int row[] : arr) {
            System.out.println(Arrays.toString(row));
        }

        System.out.println("Result is "+ Cal(arr,r1,r2, c1, c2));

    }
}
