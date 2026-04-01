// package DataStructure.LinkedList;
// // Time complexiety 0(n)
// // space complexiety 0(1  )
// class LinkedList
// {
//     Node head;

//     class Node {
//         int data;
//         Node next;

//         Node(int d) {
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
//     public void MidEleFind()
//     {
//         int count = 0;
//         int i = 0;
//         Node temp = head;
//         while(temp!=null)
//         {
//             temp = temp.next;
//             count++;

//         }
      
//         int mid = count/2;
       
//         Node temp1 = head;
//         while(i<mid)
//         {
//             temp1 = temp1.next;
//             i++;
//         }
//         System.out.println("Mid element is: " + temp1.data);

//     }
    
//     public void DisplayLL() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + " ");
//             temp = temp.next;
//         }
//     }
// }
// public class MiddileOfLinkedList
// {
//     public static void main(String[] args) 
//     {
//         LinkedList list = new LinkedList();
//         list.InsertAtEnd(2);
//         list.InsertAtEnd(4);
//         list.InsertAtEnd(8);
//         list.InsertAtEnd(12);
//         list.InsertAtEnd(20);
//         list.DisplayLL();
//         list.MidEleFind();
//     }
// }
