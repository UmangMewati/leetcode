import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {

        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        Arrays.fill(left, 1);
        Arrays.fill(right, 1);

        int ans = 1;

        // Find non-decreasing subarray ending at each index
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }

            ans = Math.max(ans, left[i]);
        }

        // Find non-decreasing subarray starting at each index
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Try replacing each element
        for (int i = 0; i < n; i++) {

            int a = (i > 0) ? left[i - 1] : 0;
            int b = (i < n - 1) ? right[i + 1] : 0;

            if (i > 0 && i < n - 1 &&
                nums[i - 1] > nums[i + 1]) {

                ans = Math.max(ans, Math.max(a + 1, b + 1));

            } else {

                ans = Math.max(ans, a + b + 1);
            }
        }

        return ans;
    }
}