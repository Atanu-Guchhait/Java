import java.util.Scanner;

class pallindrome{
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
       
        // System.out.print("Enter a number :");
        // int number = obj.nextInt();

        // int  rev=0,n = number;

        // while (number!=0) {
        //     rev=rev*10+number%10;                 // pallindrome number
        //     number/=10;
        // }
        // if(n==rev){
        //     System.out.println("Number is pallindrome ");
        // }else{
        //     System.out.println("Number is not pallindrome ");
        // }  


        // System.out.print("Enter a String :");
        // StringBuffer str = new StringBuffer(obj.next());
        // StringBuffer str1 = new StringBuffer(str);

        // str.reverse();
        //     System.out.println(str);             //using mutable string
        //     System.out.println(str1);
        // if(str.equals(str1)){
        //     System.out.println("String is pallindrome");
        // }else{
        //     System.out.print("String is not pallimdrome ");
        // }

        System.out.print("Enter a string : ");
        String str = obj.next();

        String str1 = str;
        String str2="";

        for(int i=str.length()-1;i>=0;i--){         //using immmutable string
            str2+=str.charAt(i);
        }
        System.out.println(str2);
        System.out.println(str1);
        if(str1.equals(str2)){
            System.out.println("String is pallindrome");
     }else{
             System.out.print("String is not pallimdrome ");
   }
        


        

    }
}