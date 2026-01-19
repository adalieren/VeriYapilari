package org.example;

public class Linkedlist {
    private Node head;

    public Linkedlist() {
        head = null;
    }

    public void ekle(String data) {
        Node newNode = new Node(data, null);

        if (head == null) {
            head = newNode;
        } else {
            Node curr = head;
            while (curr.getNext() != null) {
                curr = curr.getNext();
            }
            curr = newNode;
        }

    }

    public int NodeLength(Node head) {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.getNext();
        }
        return count;
    }

    public void yazdir() {
        Node curr = head;

        while (curr != null) {
            System.out.print((curr.getData()) + "->");
            curr = curr.getNext();
        }
        System.out.print("null");
    }
    public Node findNth(Node head, int n) {
        int count = 1;
        Node current = head;

        while (current != null) {
            if (count == n) {
                return current;
            }
            count++;
            current = current.getNext();
        }
        return null;
    }
    public String rastgele() {
        double random = Math.random();
        return findNth(head, (int) random).toString();
    }
}
