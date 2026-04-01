package DataStructure.LinkedList;

class LinkedList {
    Node head;

    class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }
    // Implementation of insertion of a node at the end

    public void InsertAtEnd(int newData) {
        Node newNode = new Node(newData);
        // Check linked list is empty or not
        if (head == null) {
            head = new Node(newData);
            return;
        }
        // else if not empty
        newNode.next = null;
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        return;
    }

    public void DisplayAll() {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data + " ");
            temp = temp.next;
        }
    }

    public void ReverseAll() {
        Node curr = head;
        Node prev = null;
        Node nextNode = null;

        while (curr != null) {
            nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }
        head = prev;
        return;
    }
}

class Demo {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();
        list.InsertAtEnd(100);
        list.InsertAtEnd(200);
        list.InsertAtEnd(300);
        list.InsertAtEnd(400);
        list.DisplayAll();
        System.out.println("?????????????????");
        list.ReverseAll();
        list.DisplayAll();
    }
}

   

