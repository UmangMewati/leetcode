
class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {
        int[] prereq = new int[n];

        // Build prerequisite bitmasks
        for (int[] e : edges) {
            int u = e[0], v = e[1];
            prereq[v] |= (1 << u);
        }

        int total = 1 << n;
        int[] dp = new int[total];

        // -1 means unreachable state
        Arrays.fill(dp, -1);
        dp[0] = 0;

        for (int mask = 0; mask < total; mask++) {
            if (dp[mask] == -1) continue;

            int pos = Integer.bitCount(mask) + 1;

            for (int v = 0; v < n; v++) {

                // Already processed
                if ((mask & (1 << v)) != 0) continue;

                // Not all prerequisites are processed
                if ((prereq[v] & mask) != prereq[v]) continue;

                int newMask = mask | (1 << v);

                int profit = dp[mask] + score[v] * pos;

                dp[newMask] = Math.max(dp[newMask], profit);
            }
        }

        return dp[total - 1];
    }
}
