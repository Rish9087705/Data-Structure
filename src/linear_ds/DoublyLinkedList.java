package linear_ds;

class DubNode {
    int data;
    DubNode prev;
    DubNode next;
    
    public DubNode(int data) {
        this.data = data;
        this.prev = null;
        this.next = null;
    }
}
class DubMethods {
    DubNode head;
    public void addFront(int data) {
        DubNode newNode = new DubNode(data);
        if (head == null) {
            head = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }
    public void addEnd(int data) {
        DubNode newNode = new DubNode(data);
        if (head == null) {
            head = newNode;
            return;
        }
        DubNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
        newNode.prev = temp;
    }
    public void deleteNode(int data) {
        if (head == null) return;
        DubNode temp = head;
        if (temp.data == data) {
            head = temp.next;
            if (head != null) head.prev = null;
            return;
        }
        while (temp != null && temp.data != data) {
            temp = temp.next;
        }
        if (temp == null) return;
        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
    }
    public void printList() {
        DubNode temp = head;
        System.out.print("List: ");
        while (temp != null) {
            System.out.print(temp.data + " <--> ");
            temp = temp.next;
        }
        System.out.println();
    }
}
public class DoublyLinkedList {
    public static void main(String[] args) {
        DubMethods list = new DubMethods();
        list.addFront(20);
        list.addFront(10);
        list.addEnd(30);
        list.addEnd(40);
        list.printList(); 
        list.deleteNode(40);
        list.printList();  
        list.deleteNode(10);
        list.printList(); 
    }
}
