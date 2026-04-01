package DataStructure.Queue;

// import java.util.*;

// public class implementingQueueUseStack 
// {
//     public static void main(String []args)
//     {
//         Stack<Integer> s1 = new Stack<>();
//         Stack<Integer> s2 = new Stack<>();

//         s1.push(11);
//         s1.push(19);
//         s1.push(32);
//         s1.push(43);
    
//         s2.push(s1.pop());
//         s2.push(s1.pop());
//         s2.push(s1.pop());
//         s2.push(s1.pop());

//         System.out.println(s2.pop());
//         System.out.println(s2.pop());
//         System.out.println(s2.pop());
//         System.out.println(s2.pop());
        

//     }
// }


// 2nd Solution

// time complexiety : insertion 0(1)
// Deque 0(n)
// space complexiety 0(1)

import java.util.*;

import DataStructure.Stack.pushAndPop;

public class implementingQueueUseStack {
    static Stack<Integer> s1 = new Stack<>();
    static Stack<Integer> s2 = new Stack<>();

    public static void Enqueue(int data)
    {
        s1.push(data);
    }

    public static int Deque()
    {
       if(s2.empty())
       {
        if(s1.empty())
        {
            System.out.println("Underflow");
            System.exit(0);
        }
       }

       while (!s1.isEmpty()) {
            s2.push(s1.pop());
       }

       return s2.pop();

       
        
    }
    public static void main(String[] args) {
        

        Enqueue(10);
        Enqueue(20);
        Enqueue(30);
        System.out.println("Deque Element is " + Deque());
        System.out.println("Deque Element is " + Deque());
        System.out.println("Deque Element is " + Deque());

    }
}
