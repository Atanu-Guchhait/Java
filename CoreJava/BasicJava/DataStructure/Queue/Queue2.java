package DataStructure.Queue;

import java.util.*;

class Queue
{
    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();

    public static void Enqueue(int val)
    {
        s1.push(val);
    }

    public static int Deque()
    {
        if(s2.isEmpty())
        {
            if(!s1.isEmpty())
            {
                s2.push(s1.pop());
            }
        }

        return s2.pop();
    }

    public static void Display()
    {
        System.out.println(s1);
    }
}
class Demo
{
    public static void main(String []args)
    {
        Queue q = new Queue();
        q.Enqueue(10);
        q.Enqueue(20);
        q.Enqueue(201);
        q.Enqueue(200);

        q.Display();
        System.out.println(q.Deque());
        System.out.println(q.Deque());
        System.out.println(q.Deque());
        
    }

}
