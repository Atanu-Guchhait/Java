package DataStructure.Queue;

// pop - 0(1)
// push - 0(n)
// space complexiety 0(n)
import java.util.*;

public class QueueUsingStack 
{
    static Queue<Integer> q1  =new LinkedList<>();
    static Queue<Integer> q2 = new LinkedList<>();

    public static void push(int data)
    {
        while (!q1.isEmpty()) 
        {
            q2.add(q1.peek());
            q1.poll();

        }

        q1.add(data);

        while (!q2.isEmpty()) 
        {
            q1.add(q2.peek());
            q2.poll();   
        }

    }

    public static int pop()
    {
        return q1.remove();
    }
    

    public static void main(String []args)
    {
        push(0);
        push(1);
        push(2);

        System.out.println(pop());
        System.out.println(pop());
        System.out.println(pop());

    }
}
