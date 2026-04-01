// package DataStructure.LinkedList;
// // Time complexiety 0(n)
// // Space complexiety 0(1)
// import DataStructure.LinkedList.LinkedList.Node;

// class LinkedList
// {
//     Node head;

//     class Node
//     {
//         int data;
//         Node next;

//         Node(int d)
//         {
//             data = d;
//             next = null;
//         }
//     }

//     public void InsertAtEnd(int newData) {
//         Node newNode = new Node(newData);
//         // Check linked list is empty or not
//         if (head == null) {
//             head = new Node(newData);
//             return;
//         }
//         // else if not empty
//         newNode.next = null;
//         Node temp = head;
//         while (temp.next != null) {
//             temp = temp.next;
//         }
//         temp.next = newNode;
//         return;
//     }

//     public void ReverseAll(Node curr, Node prev)
//     {
//         if(curr.next == null)
//         {
//             head = curr;
//             curr.next = prev;
//             return;
//         }

//         Node newPtr = curr.next;
//         curr.next = prev;
//         ReverseAll(newPtr, curr);


//     }

//     public void DisplayLL() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + " ");
//             temp = temp.next;
//         }
//     }
// }
// public class RecurrsiveRevLL 
// {
//     public static void main(String[] args) 
//     {
//         LinkedList list = new LinkedList();
//         list.InsertAtEnd(10);
//         list.InsertAtEnd(20);
//         list.InsertAtEnd(30);
//         list.InsertAtEnd(40);
//         list.DisplayLL();
//         System.out.println(">>>>>>>>>>>>>>>");
//         list.ReverseAll(list.head, null);
//         list.DisplayLL();
//     }
// }