import java.util.Scanner;

class reverseString{
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter a String :");

        //Using StringBuffer
        StringBuffer str = new StringBuffer(obj.next());
        str.reverse();
        System.out.print(str);
        // String str = obj.next();

        //using for loop

        // for(int i=str.length()-1;i>=0;i--){
        //     System.out.print(str.charAt(i));
        // }
    }
}
