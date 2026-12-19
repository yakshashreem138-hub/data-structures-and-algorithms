package com.assignment.dsa.dp;

/** Problem 8 (second item in source PDF): Count structurally unique BSTs (Catalan DP). */
public class UniqueBinarySearchTrees {
    public int numTrees(int n) {
        long[] dp = new long[n + 1];
        dp[0] = 1;
        for (int nodes = 1; nodes <= n; nodes++) {
            for (int root = 1; root <= nodes; root++)
                dp[nodes] += dp[root - 1] * dp[nodes - root];
        }
        return (int) dp[n];
    }
}
