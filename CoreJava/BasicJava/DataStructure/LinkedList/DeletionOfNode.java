// package DataStructure.LinkedList;
// // Check it another file
// import java.util.*;
// import java.util.Scanner;

// class LinkedList {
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

//         if (head == null) {
//             head = newNode;
//             return;
//         }

//         newNode.next = null;
//         Node temp = head;

//         while (temp.next != null) {
//             temp = temp.next;
//         }
//         temp.next = newNode;
//     }

//     public void InsertAtFirst(int newData) {
//         Node newNode = new Node(newData);
//         if (head == null) {
//             return;
//         }
//         newNode.next = null;
//         Node temp = newNode;
//         newNode.next = head;
//         head = newNode;

//     }

//     public void InsertAtPossition(Node prevNode, int newData) {
//         Node newNode = new Node(newData);

//         if (head == null) {
//             return;
//         }
//         newNode.next = prevNode.next;
//         prevNode.next = newNode;
//     }

//     public void DeleteNode(int possition) {
//         if (possition == 0) {
//             if (head == null) {
//                 return;
//             }
//             Node temp = head;
//             head = temp.next;
//         } else {
//             Node temp = head;
//             for (int i = 0; i < possition - 1 && temp != null && temp.next != null; i++) {
//                 temp = temp.next;
//             }
//             temp.next = temp.next.next;
//         }
//     }

//     public void DisplayLL() {
//         Node temp = head;
//         while (temp != null) {
//             System.out.println(temp.data + " ");
//             temp = temp.next;
//         }
//     }
// }

// class Problem {
//     public static void main(String[] args) {
//         LinkedList list = new LinkedList();
//         list.InsertAtEnd(10);
//         list.InsertAtEnd(20);
//         list.InsertAtEnd(30);
//         list.InsertAtEnd(40);
//         list.InsertAtFirst(1000);
//         list.InsertAtPossition(list.head.next.next, 2000);
//         list.DeleteNode(0);
//         list.DeleteNode(3);
//         list.DisplayLL();
//     }
// }
