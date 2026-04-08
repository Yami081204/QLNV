package avl;

import model.Employee;

public class AVLNode {

    Employee data;
    int height;
    AVLNode left;
    AVLNode right;

    public AVLNode(Employee data) {
        this.data = data;
        this.height = 1;
    }
}