package linear_ds;

public class CircularDoublyLinked {
    private static class Node {
        int data;
        Node next;
        Node prev;
        Node(int data) {
            this.data = data;
            this.next = this.prev = null;
        }
    }
    private Node head = null;
    public void insertEnd(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            head.next = head.prev = head;
        } else {
            Node tail = head.prev;
            newNode.next = head;
            newNode.prev = tail;
            tail.next = newNode;
            head.prev = newNode;
        }
    }
    public void insertBeginning(int data) {
        insertEnd(data);      
        head = head.prev;     
    }

    public void insertAtPosition(int data, int position) {
        if (position < 1) {
            System.out.println("Invalid position.");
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
            Node nextNode = temp.next;
            temp.next = newNode;
            newNode.prev = temp;
            newNode.next = nextNode;
            nextNode.prev = newNode;
        } else {
            System.out.println("Position out of bounds.");
        }
    }
    public void displayForward() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node temp = head;
        System.out.print("Forward: ");
        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(back to head)");
    }
    public void displayReverse() {
        if (head == null) {
            System.out.println("List is empty.");
            return;
        }
        Node tail = head.prev;
        Node temp = tail;
        System.out.print("Reverse: ");
        do {
            System.out.print(temp.data + " <-> ");
            temp = temp.prev;
        } while (temp != tail);
        System.out.println("(back to tail)");
    }
    public static void main(String[] args) {
        CircularDoublyLinked cdll = new CircularDoublyLinked();

        cdll.insertEnd(10);
        cdll.insertEnd(20);
        cdll.insertEnd(30);
        cdll.displayForward(); 
        cdll.displayReverse();  
        cdll.insertBeginning(5);
        cdll.displayForward();  
        cdll.insertAtPosition(25, 4);
        cdll.displayForward(); 
        cdll.displayReverse();  
    }
}
