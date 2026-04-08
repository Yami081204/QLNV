package datastructures.linkedlist;

import model.Employee;

public class ListNode {
    public Employee data;
    public ListNode next;
    public ListNode prev;

    public ListNode(Employee data) {
        this.data = data;
        this.next = null;
        this.prev = null;
    }
}