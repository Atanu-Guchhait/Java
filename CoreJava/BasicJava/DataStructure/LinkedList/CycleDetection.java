// package DataStructure.LinkedList;
// // Floyd's cycle detction Algorithm
// // Or we can also say Hare-Tortoise ALgorithm

// class LinkedList
// {
// Node head;

// class Node
// {
// int data;
// Node next;

// Node(int d)
// {
// data = d;
// next = null;
// }
// }
// // Implementation of insertion of a node at the end

// public void InsertAtEnd(int newData)
// {
// Node newNode = new Node(newData);
// // Check linked list is empty or not
// if(head == null)
// {
// head = new Node(newData);
// return;
// }
// // else if not empty
// newNode.next = null;
// Node temp = head;
// while (temp.next!=null)
// {
// temp = temp.next;
// }
// temp.next = newNode;
// return;
// }

// public void InsertAtFirst(int newData) {
// Node newNode = new Node(newData);

// newNode.next = head;
// head = newNode;

// }

// public void InsertAtAnyPossition(Node Previous, int newData) {
// if (Previous == null) {
// System.out.println("Previous node does not contain null value");
// return;
// }

// Node newNode = new Node(newData);
// newNode.next = Previous.next;
// Previous.next = newNode;

// }
// public void DetectLoop()
// {
//     Node fast = head;
//     Node slow = head;
//     int flag = 0;
//     while(fast!=null && fast.next!=null && slow!=null)
//     {
//         fast = fast.next.next;
//         slow = slow.next;

//         if(fast == slow)
//         {
//           flag = 1;
//         }
//         else
//         {
//             flag = 0;
//         }
//     }
  
//     if(flag!=0)
//     {
//         System.out.println("Loop is detected");
//     }
//     else
//     {
//         System.out.println("Loop is not detected");
//     }

    
// }

// public void CircularLinkList()
// {
//     Node temp = head;
//     while(temp.next!=null)
//     {
//         temp = temp.next;
//     }
//     temp.next = head;
// }


// public void DisplayLL() {
// Node temp = head;
// while (temp != null) {
// System.out.print(temp.data + " ");
// temp = temp.next;
// }
// }


// }
// public class CycleDetection
// {
// public static void main(String[] args)
// {
// LinkedList list = new LinkedList();
// list.InsertAtEnd(12);
// list.InsertAtEnd(10);
// list.InsertAtEnd(13);
// list.InsertAtEnd(14);
// list.InsertAtEnd(134);
// list.DisplayLL();
// list.DetectLoop();

// DataStructure.LinkedList.LinkedList.Node temp = list.head;
// while (temp != null) {
//     System.out.print(temp.data + " ");
//     temp = temp.next;
// }
// list.DetectLoop();







// }
// }
