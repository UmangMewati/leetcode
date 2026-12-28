
class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;

        // Step 1: Calculate coverage of existing bulbs
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = Math.max(0, i - lights[i]);
                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;
                diff[right + 1]--;
            }
        }

        // Step 2: Determine visible positions
        boolean[] visible = new boolean[n];
        int count = 0;

        for (int i = 0; i < n; i++) {
            count += diff[i];
            visible[i] = count > 0;
        }

        // Step 3: Greedily install additional bulbs
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (!visible[i]) {
                ans++;

                // Place bulb at i + 1 (or n - 1 at the end)
                int pos = Math.min(i + 1, n - 1);

                // New bulb illuminates pos-1 to pos+1
                int left = Math.max(0, pos - 1);
                int right = Math.min(n - 1, pos + 1);

                for (int j = left; j <= right; j++) {
                    visible[j] = true;
                }
            }
        }

        return ans;
    }
}
