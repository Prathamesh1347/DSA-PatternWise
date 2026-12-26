package com.nt.Array.SlidingWindow;
public class MaxSumSubarrayK {

    // Finds the maximum sum of any contiguous subarray of size k
    public static int maxSubarraySum(int[] nums, int k) {
        int windowSum = 0;
        int maxSum = Integer.MIN_VALUE;
        int low = 0;

        for (int high = 0; high < nums.length; high++) {
            // 1. Expand window by adding the incoming element at 'high'
            windowSum += nums[high];

            // 2. Once the window hits size 'k', record answer and slide forward
            if (high - low + 1 == k) {
                maxSum = Math.max(maxSum, windowSum);

                // 3. Remove outgoing element at 'low' and shrink from left
                windowSum -= nums[low];
                low++;
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int[] nums = {1, 0, 3, 5, 2, 1, 4};
        int k = 3;
        System.out.println("Max sum of size " + k + ": " + maxSubarraySum(nums, k)); // Expected: 10 (3 + 5 + 2)
    }
}