package datastructures.linkedlist;

import model.Employee;
import java.util.ArrayList;
import java.util.List;

public class EmployeeLinkedList {

    private ListNode head;
    private ListNode tail;
    private int size;

    public void add(Employee e) {
        ListNode newNode = new ListNode(e);

        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }

        size++;
    }

    public Employee findById(String id) {
        ListNode temp = head;

        while (temp != null) {
            if (temp.data.getId().equals(id)) {
                return temp.data;
            }
            temp = temp.next;
        }
        return null;
    }

    public void removeById(String id) {
        ListNode temp = head;

        while (temp != null) {
            if (temp.data.getId().equals(id)) {

                if (temp.prev != null)
                    temp.prev.next = temp.next;
                else
                    head = temp.next;

                if (temp.next != null)
                    temp.next.prev = temp.prev;
                else
                    tail = temp.prev;

                size--;
                return;
            }
            temp = temp.next;
        }
    }

    public List<Employee> toList() {
        List<Employee> list = new ArrayList<>();
        ListNode temp = head;

        while (temp != null) {
            list.add(temp.data);
            temp = temp.next;
        }

        return list;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }
}