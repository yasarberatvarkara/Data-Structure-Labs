/*
 * CENG201 - Lab 5
 * Student Name: Yaşar Berat Varkara
 * Student ID: 230446011
 * Lab Date: 25.12.2026
 * Original solution credit: see README.md
 */
package exercise2;

public class Node {
    String customerName;
    Node next;
    public Node(String customerName) {
        this.customerName = customerName;
        this.next = null;
    }
}
