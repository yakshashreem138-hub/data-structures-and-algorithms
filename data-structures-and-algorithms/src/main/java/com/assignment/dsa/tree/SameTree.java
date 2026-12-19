package com.assignment.dsa.tree;

import com.assignment.dsa.common.TreeNode;

/** Problem 11: Check structural and value equality of two binary trees. */
public class SameTree {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == q;
        return p.val == q.val && isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
