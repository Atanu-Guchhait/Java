package ApnaCollege;
import java.util.Scanner;

public class ValidPalindrome {
  
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        String reverseStr = "";
        String str = "A man, a plan, a canal: panama";
        String newStr = str.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        for(int i=str.length()-1;i>=0;i--)
        {
            reverseStr+=newStr.charAt(i);
        }
        System.out.println(reverseStr);
        System.out.println(newStr);

        if(newStr.equals(reverseStr))
        {
            System.out.println("Valid Palindrome");
        }
        else
        {
            System.out.println("Not valid palindrome");
        }
    
    }
}
