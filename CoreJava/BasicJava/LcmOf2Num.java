import java.util.Scanner;


public class LcmOf2Num {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.println("Enter a1 number : ");
        int number = obj.nextInt();

        System.out.println("Enter a2 number : ");
        int number2 = obj.nextInt();

        int ans = (number > number2) ? number : number2;

        while(true){
            if(ans%number==0 && ans%number2==0){
                break;
            }
            ans++;
        }

        System.out.println("LCM is " + ans);

 

       




    }
}
