public class SinglyLinkedList {
    private Node head;

    public SinglyLinkedList() {
        this.head = null;
    }

    public void insertAtHead(Object data) {
        Node newNode = new Node(data);
        newNode.setNext(head);
        head = newNode;
    }

    public void insertAtTail(Object data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node current = head;
        while (current.getNext() != null) {
            current = current.getNext();
        }

        current.setNext(newNode);
    }

    public void deleteAtHead() {
        if (head != null) {
            head = head.getNext();
        }
    }

    public void displayList() {
        Node current = head;
        if (current == null) {
            System.out.println("List kosong.");
            return;
        }
        
        System.out.print("Singly Linked List: ");
        while (current != null) {
            System.out.print("[" + current.getData().toString() + "]");
            if (current.getNext() != null) {
                System.out.print(" -> ");
            }
            current = current.getNext();
        }
        System.out.println();
    }
}