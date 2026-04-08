package service;

import model.Employee;
import sort.*;
import avl.AVLTree;

import datastructures.linkedlist.EmployeeLinkedList;
import datastructures.stack.EmployeeStack;
import datastructures.stack.Action;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private EmployeeLinkedList employees = new EmployeeLinkedList();
    private AVLTree avlTree = new AVLTree();

    private EmployeeStack<Action> undoStack = new EmployeeStack<>();
    private EmployeeStack<Action> redoStack = new EmployeeStack<>();

    // ================= ADD =================
    public void addEmployee(String id, String name, double salary) {

        if (findById(id) != null)
            throw new RuntimeException("ID already exists!");

        Employee e = new Employee(id, name, salary);

        employees.add(e);
        avlTree.insert(e);

        undoStack.push(new Action(Action.ActionType.ADD, null, cloneEmployee(e)));
        redoStack.clear();
    }

    // ================= DELETE =================
    public void deleteEmployee(String id) {

        Employee e = findById(id);
        if (e == null)
            throw new RuntimeException("Employee not found!");

        employees.removeById(id);
        avlTree.delete(id);

        undoStack.push(new Action(Action.ActionType.DELETE, cloneEmployee(e), null));
        redoStack.clear();
    }

    // ================= UPDATE =================
    public void updateEmployee(String id, String name, double salary) {

        Employee current = findById(id);
        if (current == null)
            throw new RuntimeException("Employee not found!");

        Employee before = cloneEmployee(current);

        avlTree.delete(id);

        current.setName(name);
        current.setSalary(salary);

        avlTree.insert(current);

        Employee after = cloneEmployee(current);

        undoStack.push(new Action(Action.ActionType.UPDATE, before, after));
        redoStack.clear();
    }

    // ================= UNDO =================
    public void undo() {

        if (undoStack.isEmpty())
            throw new RuntimeException("Nothing to undo!");

        Action action = undoStack.pop();

        switch (action.getType()) {

            case ADD -> {
                Employee added = action.getAfter();

                employees.removeById(added.getId());
                avlTree.delete(added.getId());
            }

            case DELETE -> {
                Employee deleted = cloneEmployee(action.getBefore());

                employees.add(deleted);
                avlTree.insert(deleted);
            }

            case UPDATE -> {
                Employee before = action.getBefore();
                Employee current = findById(before.getId());

                avlTree.delete(before.getId());

                current.setName(before.getName());
                current.setSalary(before.getSalary());

                avlTree.insert(current);
            }
        }

        redoStack.push(action);
    }

    // ================= REDO =================
    public void redo() {

        if (redoStack.isEmpty())
            throw new RuntimeException("Nothing to redo!");

        Action action = redoStack.pop();

        switch (action.getType()) {

            case ADD -> {
                Employee added = cloneEmployee(action.getAfter());

                employees.add(added);
                avlTree.insert(added);
            }

            case DELETE -> {
                Employee deleted = action.getBefore();

                employees.removeById(deleted.getId());
                avlTree.delete(deleted.getId());
            }

            case UPDATE -> {
                Employee after = action.getAfter();
                Employee current = findById(after.getId());

                avlTree.delete(after.getId());

                current.setName(after.getName());
                current.setSalary(after.getSalary());

                avlTree.insert(current);
            }
        }

        undoStack.push(action);
    }

    // ================= SEARCH =================
    public List<Employee> search(String keyword, String type) {

        List<Employee> result = new ArrayList<>();

        for (Employee e : employees.toList()) {

            switch (type) {

                case "By ID" -> {
                    if (e.getId().equalsIgnoreCase(keyword))
                        result.add(e);
                }

                case "By Name" -> {
                    if (e.getName().toLowerCase().contains(keyword.toLowerCase()))
                        result.add(e);
                }

                case "By Salary" -> {
                    try {
                        double sal = Double.parseDouble(keyword);
                        if (e.getSalary() == sal)
                            result.add(e);
                    } catch (Exception ignored) {}
                }
            }
        }

        return result;
    }

    // ================= SORT =================
    public void sort(String type, boolean ascending) {

        List<Employee> tempList = employees.toList();

        switch (type) {

            case "By ID" ->
                    QuickSort.sort(tempList, SortUtils.byId());

            case "By Name" ->
                    MergeSort.sort(tempList, SortUtils.byName());

            case "By Salary" ->
                    QuickSort.sort(tempList, SortUtils.bySalary());
        }

        if (!ascending) {
            reverseList(tempList);
        }

        // cập nhật lại LinkedList
        employees = new EmployeeLinkedList();
        for (Employee e : tempList) {
            employees.add(e);
        }
    }

    // ================= GET ALL =================
    public List<Employee> getAllEmployees() {
        return employees.toList();
    }

    // ================= FIND =================
    private Employee findById(String id) {
        return avlTree.search(id);
    }

    // ================= CLONE =================
    private Employee cloneEmployee(Employee e) {
        return new Employee(e.getId(), e.getName(), e.getSalary());
    }

    // ================= REVERSE =================
    private void reverseList(List<Employee> list) {

        int left = 0;
        int right = list.size() - 1;

        while (left < right) {
            Employee temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);

            left++;
            right--;
        }
    }
}