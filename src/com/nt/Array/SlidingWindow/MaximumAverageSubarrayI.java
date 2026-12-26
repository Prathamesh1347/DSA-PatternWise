package com.nt.Array.SlidingWindow;
// Pattern: Fixed-Size Sliding Window
// Trigger: Contiguous subarray of fixed length k -> add incoming nums[i], subtract outgoing nums[i - k]
// Tip: Track maxsum as int inside the loop, cast to (double) once at return to avoid precision issues

public class MaximumAverageSubarrayI {

    public static double findMaxAverage(int[] nums, int k) {
        int n = nums.length;
        int sum = 0;

        // Build the first window of size k
        for (int i = 0; i < k; i++) {
            sum += nums[i];
        }

        int maxsum = sum;

        // Slide the window across the rest of the array
        for (int i = k; i < n; i++) {
            sum = sum - nums[i - k] + nums[i];
            if (sum > maxsum) {
                maxsum = sum;
            }
        }

        return (double) maxsum / k;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 12, -5, -6, 50, 3};
        int k1 = 4;
        System.out.println("Test 1: " + findMaxAverage(nums1, k1)); // Expected: 12.75

        int[] nums2 = {5};
        int k2 = 1;
        System.out.println("Test 2: " + findMaxAverage(nums2, k2)); // Expected: 5.0
    }
}