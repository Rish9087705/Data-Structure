package linear_ds;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class SinglyLinkedList {
    Node head;

    // Search method to find the position of an element in the list
    public int search(int key) {
        Node current = head;
        int position = 0;
        while (current != null) {
            if (current.data == key) {
                return position; // found
            }
            current = current.next;
            position++;
        }
        return -1; // not found
    }

    // Print list method
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();

        Node first = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        Node fourth = new Node(40);

        list.head = first;
        first.next = second;
        second.next = third;
        third.next = fourth;

        list.printList();

        int key = 30;
        int pos = list.search(key);
        if (pos == -1) {
            System.out.println(key + " not found in the list.");
        } else {
            System.out.println(key+pos);
        }

        key = 50;
        pos = list.search(key);
        if (pos == -1) {
            System.out.println(key);
        } else {
            System.out.println(key + pos);
        }
    }
}
