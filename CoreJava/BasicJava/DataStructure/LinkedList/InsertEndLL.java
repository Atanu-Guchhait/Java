// package DataStructure.LinkedList;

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
//     // Implementation of insertion of a node at the end

//     public void InsertAtEnd(int newData)
//     {
//         Node newNode = new Node(newData);
// // Check linked list is empty or not
//         if(head == null)
//         {
//             head = new Node(newData);
//             return;
//         }
// // else if not empty
//         newNode.next = null;
//         Node temp = head;
//         while (temp.next!=null)
//         {
//             temp = temp.next;
//         }
//         temp.next = newNode;
//         return;
//     }
    
//     public void InsertAtFirst(int newData) {
//         Node newNode = new Node(newData);

//         newNode.next = head;
//         head = newNode;

//     }
    
//     public void InsertAtAnyPossition(Node Previous, int newData) {
//         if (Previous == null) {
//             System.out.println("Previous node does not contain null value");
//             return;
//         }

//         Node newNode = new Node(newData);
//         newNode.next = Previous.next;
//         Previous.next = newNode;

//     }
    

//     public void DisplayLL() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.print(temp.data + " ");
//             temp = temp.next;
//         }
//     }

// }
// public class InsertEndLL
// {
//     public static void main(String[] args) 
//     {
//         LinkedList list = new LinkedList();
//         list.InsertAtEnd(12);
//         list.InsertAtEnd(10);
//         list.InsertAtEnd(13);
//         list.InsertAtEnd(14);
//         list.InsertAtEnd(134);
//         list.DisplayLL();

//         System.out.println("After insertion 100 at the end : ");
//         list.InsertAtEnd(100);
//         list.InsertAtFirst(111);
        
//         list.InsertAtAnyPossition(list.head.next, 10000);

//         list.DisplayLL();

//     }
// }
