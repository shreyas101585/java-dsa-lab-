import java.util.Scanner;

public class Main {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;
        Node tail = null;

        
        for (int i = 0; i < n; i++) {
            Node newNode = new Node(sc.nextInt());

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
        }

        int x = sc.nextInt();

        Node current = head;
        while (current != null) {
            Node nextNode = current.next;    

            if (current.data == x) {
                if (current.prev != null) {
                    current.prev.next = current.next;
                } else {
                    head = current.next;     
                }

                if (current.next != null) {
                    current.next.prev = current.prev;
                } else {
                    tail = current.prev;     
                }
            }

            current = nextNode;
        }

    
        if (head == null) {
            System.out.println("Empty");
            sc.close();
            return;
        }

    
        StringBuilder forward = new StringBuilder();
        current = head;
        while (current != null) {
            forward.append(current.data);
            if (current.next != null) forward.append(" ");
            current = current.next;
        }
        System.out.println(forward);

        
        StringBuilder backward = new StringBuilder();
        current = tail;
        while (current != null) {
            backward.append(current.data);
            if (current.prev != null) backward.append(" ");
            current = current.prev;
        }
        System.out.println(backward);

        sc.close();
    }
}
