package com.assignment.dsa.tree;

import com.assignment.dsa.common.TreeNode;
import java.util.ArrayList;
import java.util.List;

/** Problem 9: Generate every structurally unique BST containing values 1..n. */
public class GenerateUniqueBinarySearchTrees {
    public List<TreeNode> generateTrees(int n) {
        if (n == 0) return new ArrayList<>();
        return build(1, n);
    }
    private List<TreeNode> build(int low, int high) {
        List<TreeNode> trees = new ArrayList<>();
        if (low > high) { trees.add(null); return trees; }
        for (int rootValue = low; rootValue <= high; rootValue++) {
            List<TreeNode> leftTrees = build(low, rootValue - 1);
            List<TreeNode> rightTrees = build(rootValue + 1, high);
            for (TreeNode left : leftTrees) for (TreeNode right : rightTrees)
                trees.add(new TreeNode(rootValue, copy(left), copy(right)));
        }
        return trees;
    }
    private TreeNode copy(TreeNode node) {
        if (node == null) return null;
        return new TreeNode(node.val, copy(node.left), copy(node.right));
    }
}
