import java.util.Scanner;

public class spaceCharPrint {
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str = obj.nextLine();
    
        System.out.print(str.charAt(0));
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)==' '){
                System.out.print(str.charAt(i+1));
            }
        }
    }
}
