package com.assignment.dsa.tree;

import com.assignment.dsa.common.TreeNode;

/** Problem 12: Recover a BST where exactly two node values were swapped. */
public class RecoverBinarySearchTree {
    private TreeNode first, second, previous;
    public void recoverTree(TreeNode root) {
        first = second = previous = null;
        inorder(root);
        if (first != null && second != null) { int temp = first.val; first.val = second.val; second.val = temp; }
    }
    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        if (previous != null && previous.val > node.val) {
            if (first == null) first = previous;
            second = node;
        }
        previous = node;
        inorder(node.right);
    }
}
