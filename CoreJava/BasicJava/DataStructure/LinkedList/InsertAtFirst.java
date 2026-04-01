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

//     public void InsertAtFirst(int newData)
//     {
//         Node newNode = new Node(newData);

//        newNode.next = head;
//        head = newNode;
        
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

//     public void DisplayLL()
//     {
//         Node temp = head;
//         while(temp!=null)
//         {
//             System.out.println(temp.data);
//             temp = temp.next;
//         }
        
//     }
// }
// public class InsertAtFirst
// {
//     public static void main(String[] args) 
//     {
     
//         LinkedList list = new LinkedList();
//         list.InsertAtFirst(10);
//         list.InsertAtFirst(110);
//         list.DisplayLL();
//     }
// }
