public class Solution {
    public int rob(int[] nums) {
        // Edge case: If there is only 1 house, rob it immediately.
        if (nums.length == 1) return nums[0];

        // Compare the two linear scenarios and pick the higher payout:
        // 1. Houses from index 0 to n - 2 (skip last)
        // 2. Houses from index 1 to n - 1 (skip first)
        return Math.max(
            robLinear(nums, 0, nums.length - 2),
            robLinear(nums, 1, nums.length - 1)
        );
    }

    // Exact same logic from House Robber I, just bounded by 'start' and 'end'
    private int robLinear(int[] nums, int start, int end) {
        int rob1 = 0, rob2 = 0;

        for (int i = start; i <= end; i++) {
            int temp = Math.max(nums[i] + rob1, rob2);
            rob1 = rob2;
            rob2 = temp;
        }
        return rob2;
    }
}
