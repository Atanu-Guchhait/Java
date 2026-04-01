import java.util.Scanner;

public class fibonacciSeries {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter term : ");
        int term = obj.nextInt();

        int a=0,b=1,c;

       for(int i=1;i<=term;i++){
        System.out.print(a + " ");//0112
        c=a+b;//1 2 3 5
        a=b;//1 1 2 3
        b=c;//1 2 3
        
       }

      

    }

}
