
class Solution {
    public long subArrayRanges(int[] nums) {
        return sum(nums, true) - sum(nums, false);
    }

    private long sum(int[] nums, boolean isMax) {
        int n = nums.length;
        int[] stack = new int[n];
        int top = -1;
        long ans = 0;

        for (int i = 0; i <= n; i++) {

            while (top >= 0 &&
                  (i == n || (isMax
                    ? nums[stack[top]] < nums[i]
                    : nums[stack[top]] > nums[i]))) {

                int idx = stack[top--];

                int left = top >= 0 ? stack[top] : -1;
                int right = i;

                long count = (long)(idx - left) * (right - idx);

                ans += (long) nums[idx] * count;
            }

            if (i < n) {
                stack[++top] = i;
            }
        }

        return ans;
    }
}
