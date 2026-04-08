package datastructures.array;

import model.Employee;

public class ArrayEmployeeList {
    private Employee[] employees;
    private int size;

    public ArrayEmployeeList(int capacity) {
        employees = new Employee[capacity];
        size = 0;
    }

    public void add(Employee e) {
        if (size >= employees.length) {
            throw new RuntimeException("Array is full!");
        }
        employees[size++] = e;
    }

    public Employee get(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();
        return employees[index];
    }

    public int size() {
        return size;
    }

    public Employee[] toArray() {
        Employee[] arr = new Employee[size];
        System.arraycopy(employees, 0, arr, 0, size);
        return arr;
    }
}