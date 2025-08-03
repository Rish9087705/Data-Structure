package linear_ds;

public class CircularlyLinkedList {
    
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head = null;

    public void insert(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            newNode.next = head;
            return;
        }

        Node temp = head;
        while (temp.next != head) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.next = head;
    }

    public void deleteAtPosition(int position) {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        if (position == 1) {
            if (head.next == head) {
                head = null;
                return;
            }

            Node last = head;
            while (last.next != head) {
                last = last.next;
            }

            head = head.next;
            last.next = head;
            return;
        }

        Node current = head;
        Node prev = null;
        int count = 1;

        while (count < position) {
            prev = current;
            current = current.next;
            if (current == head) {
                System.out.println("Position out of bounds.");
                return;
            }
            count++;
        }

        prev.next = current.next;
    }

    public void printList() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(head)");
    }

    public static void main(String[] args) {
        CircularlyLinkedList cll = new CircularlyLinkedList();

        cll.insert(10);
        cll.insert(20);
        cll.insert(30);
        cll.insert(40);
        cll.insert(50);

        System.out.println("Original list:");
        cll.printList();

        cll.deleteAtPosition(3);
        System.out.println("After deleting at position 3:");
        cll.printList();

        cll.deleteAtPosition(1); 
        System.out.println("After deleting head:");
        cll.printList();

        cll.deleteAtPosition(10);
    }
}
