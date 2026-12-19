package com.assignment.dsa;

import com.assignment.dsa.common.*;
import com.assignment.dsa.stack.*;
import com.assignment.dsa.linkedlist.*;
import com.assignment.dsa.tree.*;
import com.assignment.dsa.dp.*;
import com.assignment.dsa.slidingwindow.*;
import java.util.*;

/** Lightweight dependency-free tests for the assignment examples. Run with ./run-tests.sh. */
public class AssignmentSmokeTest {
    private static void check(boolean ok, String message) { if (!ok) throw new AssertionError(message); }
    private static ListNode list(int... a) { ListNode d=new ListNode(0),t=d; for(int x:a){t.next=new ListNode(x);t=t.next;} return d.next; }
    private static List<Integer> values(ListNode n) { List<Integer> r=new ArrayList<>(); while(n!=null){r.add(n.val);n=n.next;} return r; }
    public static void main(String[] args) {
        check(new ValidParentheses().isValid("()[]{}"), "valid brackets");
        check(!new ValidParentheses().isValid("([)]"), "invalid brackets");
        check(new LongestValidParentheses().longestValidParentheses(")()())")==4, "longest parentheses");
        check(values(new MergeTwoSortedLists().mergeTwoLists(list(1,2,4),list(1,3,4))).equals(List.of(1,1,2,3,4,4)), "merge lists");
        check(values(new SwapNodesInPairs().swapPairs(list(1,2,3,4))).equals(List.of(2,1,4,3)), "swap pairs");
        check(values(new RotateList().rotateRight(list(1,2,3,4,5),2)).equals(List.of(4,5,1,2,3)), "rotate list");
        check(values(new RemoveDuplicatesFromSortedList().deleteDuplicates(list(1,1,2,3,3))).equals(List.of(1,2,3)), "remove duplicates");
        TreeNode t=new TreeNode(1,null,new TreeNode(2,new TreeNode(3),null));
        check(new BinaryTreeInorderTraversal().inorderTraversal(t).equals(List.of(1,3,2)), "inorder");
        check(new UniqueBinarySearchTrees().numTrees(3)==5, "count unique BST");
        check(new GenerateUniqueBinarySearchTrees().generateTrees(3).size()==5, "generate unique BST");
        TreeNode sym=new TreeNode(1,new TreeNode(2,new TreeNode(3),new TreeNode(4)),new TreeNode(2,new TreeNode(4),new TreeNode(3)));
        check(new SymmetricTree().isSymmetric(sym), "symmetric tree");
        check(new SameTree().isSameTree(new TreeNode(1,new TreeNode(2),null),new TreeNode(1,new TreeNode(2),null)), "same tree");
        TreeNode wrong=new TreeNode(3,new TreeNode(1),new TreeNode(4,new TreeNode(2),null));
        new RecoverBinarySearchTree().recoverTree(wrong);
        check(wrong.val==2 && wrong.right.left.val==3, "recover BST");
        check(new BinaryTreeLevelOrderTraversal().levelOrder(new TreeNode(3,new TreeNode(9),new TreeNode(20,new TreeNode(15),new TreeNode(7)))).equals(List.of(List.of(3),List.of(9,20),List.of(15,7))), "level order");
        check(Arrays.equals(new SlidingWindowMaximum().maxSlidingWindow(new int[]{1,3,-1,-3,5,3,6,7},3),new int[]{3,3,5,5,6,7}), "sliding maximum");
        check(new LongestSubarrayWithinLimit().longestSubarray(new int[]{10,1,2,4,7,2},5)==4, "longest subarray");
        System.out.println("All 15 assignment solution checks passed.");
    }
}
