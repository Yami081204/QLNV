package avl;

import model.Employee;

public class AVLTree {

    private AVLNode root;

    private int height(AVLNode n) {
        return n == null ? 0 : n.height;
    }

    private int getBalance(AVLNode n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private AVLNode rightRotate(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        return x;
    }

    private AVLNode leftRotate(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        return y;
    }

    public void insert(Employee e) {
        root = insert(root, e);
    }

    private AVLNode insert(AVLNode node, Employee e) {

        if (node == null) return new AVLNode(e);

        if (e.getId().compareTo(node.data.getId()) < 0)
            node.left = insert(node.left, e);
        else if (e.getId().compareTo(node.data.getId()) > 0)
            node.right = insert(node.right, e);
        else
            return node;

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        if (balance > 1 && e.getId().compareTo(node.left.data.getId()) < 0)
            return rightRotate(node);

        if (balance < -1 && e.getId().compareTo(node.right.data.getId()) > 0)
            return leftRotate(node);

        if (balance > 1 && e.getId().compareTo(node.left.data.getId()) > 0) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        if (balance < -1 && e.getId().compareTo(node.right.data.getId()) < 0) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public Employee search(String id) {
        return search(root, id);
    }

    private Employee search(AVLNode node, String id) {

        if (node == null) return null;

        if (id.equals(node.data.getId()))
            return node.data;

        if (id.compareTo(node.data.getId()) < 0)
            return search(node.left, id);

        return search(node.right, id);
    }

    public void delete(String id) {
        root = delete(root, id);
    }

    private AVLNode delete(AVLNode root, String id) {

        if (root == null) return null;

        if (id.compareTo(root.data.getId()) < 0)
            root.left = delete(root.left, id);
        else if (id.compareTo(root.data.getId()) > 0)
            root.right = delete(root.right, id);
        else {

            if (root.left == null) return root.right;
            if (root.right == null) return root.left;

            AVLNode temp = minValueNode(root.right);
            root.data = temp.data;
            root.right = delete(root.right, temp.data.getId());
        }

        root.height = Math.max(height(root.left), height(root.right)) + 1;
        int balance = getBalance(root);

        if (balance > 1 && getBalance(root.left) >= 0)
            return rightRotate(root);

        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        if (balance < -1 && getBalance(root.right) <= 0)
            return leftRotate(root);

        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private AVLNode minValueNode(AVLNode node) {
        while (node.left != null)
            node = node.left;
        return node;
    }
}