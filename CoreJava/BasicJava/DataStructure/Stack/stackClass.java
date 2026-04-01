package DataStructure.Stack;
import java.util.Arrays;
import java.util.Stack;

public class stackClass 
{
    public static void main(String[] args) 
    {
        Stack<Integer> s = new Stack<>();
        
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);

        System.out.println("Stack is "+  s);

        System.out.println("TopMost element is " + s.peek());

        System.out.println("Pop element is " + s.pop());

        System.out.println("Stack is " + s);

        // count from top with index 1
        System.out.println("Elment present in " +s.search(10));

        System.out.println(s.empty()); // f
        System.out.println(s.isEmpty()); //f 
    }
}
