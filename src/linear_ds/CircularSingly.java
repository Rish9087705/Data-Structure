package linear_ds;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class CircularSingly {
    private Node head = null;
    private Node tail = null;

    // Insert at end
    public void insertEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }
    }

    // Insert at beginning
    public void insertBeginning(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            newNode.next = head;
        } else {
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }
    }

    // Insert at specific position (1-based index)
    public void insertAtPosition(int data, int position) {
        if (position < 1) {
            System.out.println("Invalid position!");
            return;
        }

        if (position == 1) {
            insertBeginning(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;
        int count = 1;

        while (count < position - 1 && temp.next != head) {
            temp = temp.next;
            count++;
        }

        if (count == position - 1) {
            newNode.next = temp.next;
            temp.next = newNode;
            if (temp == tail) {
                tail = newNode;
            }
        } else {
            System.out.println("Position out of bounds.");
        }
    }

    // Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }

        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head)");
    }

    // Test the Circular Singly Linked List
    public static void main(String[] args) {
        CircularSingly csll = new CircularSingly();

        csll.insertEnd(10);
        csll.insertEnd(20);
        csll.insertEnd(30);
        csll.display(); // 10 -> 20 -> 30 -> (back to head)

        csll.insertBeginning(5);
        csll.display(); // 5 -> 10 -> 20 -> 30 -> (back to head)

        csll.insertAtPosition(25, 4);
        csll.display(); // 5 -> 10 -> 20 -> 25 -> 30 -> (back to head)
    }
}
