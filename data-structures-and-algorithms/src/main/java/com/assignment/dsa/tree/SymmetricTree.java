package com.assignment.dsa.tree;

import com.assignment.dsa.common.TreeNode;

/** Problem 10: Check whether a binary tree is a mirror of itself. */
public class SymmetricTree {
    public boolean isSymmetric(TreeNode root) { return root == null || mirror(root.left, root.right); }
    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) return a == b;
        return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}
