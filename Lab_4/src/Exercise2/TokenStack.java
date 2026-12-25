/*
 * CENG201 - Lab 4
 * Student Name: Yaşar Berat Varkara
 * Student ID: 230446011
 * Lab Date: 24.12.2026
 * Original solution credit: see README.md
 */
package Exercise2;

public class TokenStack {

    private class Node {
        String data;
        Node next;

        Node(String data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public TokenStack() {
        top = null;
    }

    public void push(String value) {
        Node newNode = new Node(value);
        newNode.next = top;
        top = newNode;
    }

    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String poppedData = top.data;
        top = top.next;
        return poppedData;
    }

    public boolean isEmpty() {
        return top == null;
    }
}
