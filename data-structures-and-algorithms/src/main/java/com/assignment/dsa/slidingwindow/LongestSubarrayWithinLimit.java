package com.assignment.dsa.slidingwindow;

import java.util.ArrayDeque;
import java.util.Deque;

/** Problem 15: Longest subarray with max(element)-min(element) <= limit. */
public class LongestSubarrayWithinLimit {
    public int longestSubarray(int[] nums, int limit) {
        Deque<Integer> max = new ArrayDeque<>(), min = new ArrayDeque<>();
        int left = 0, best = 0;
        for (int right = 0; right < nums.length; right++) {
            while (!max.isEmpty() && nums[max.peekLast()] < nums[right]) max.pollLast();
            while (!min.isEmpty() && nums[min.peekLast()] > nums[right]) min.pollLast();
            max.offerLast(right); min.offerLast(right);
            while ((long) nums[max.peekFirst()] - nums[min.peekFirst()] > limit) {
                if (max.peekFirst() == left) max.pollFirst();
                if (min.peekFirst() == left) min.pollFirst();
                left++;
            }
            best = Math.max(best, right - left + 1);
        }
        return best;
    }
}
