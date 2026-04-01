import java.util.Scanner;

class reverseNumber{
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a number :");
        int number = obj.nextInt();
        
        // int rev=0;

        // while (number!=0) {
        //     rev = rev*10 + number%10;     //using logic
        //     number/=10;
        // }

        StringBuffer num = new StringBuffer(Integer.toString(number)); //using stringBuffer
        num.reverse();
        System.out.print(num);
    }
}

