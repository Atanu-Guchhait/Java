package DataStructure.Stack;
import java.util.Scanner;
import java.util.*;

public class validParenthesis 
{
    public static Boolean isValid(String str)
    {
        char arr[] = str.toCharArray();

        Stack<Character> s = new Stack<>();

        for(char ch:arr)
        {
            if(ch == '(' || ch == '{' || ch == '[')
            {
                s.push(ch);
                continue;
            }
            else if(s.isEmpty()==true)
            {
                return false;
            }
            // because prsent elemenet is top so top = ( , [ . {
            char top = s.pop();

            if(top =='{' && ch!='}')
            {
                return false;
            }
            else if(top =='[' && ch!=']')
            {
                return false;
            }
            else if (top == '(' && ch != ')') 
            {
                return false;
            }
            
         }
         return (s.isEmpty() == true);
        
    }
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string : ");
        String str = sc.next();
        System.out.println("String is valis " + isValid(str));
    }
}
