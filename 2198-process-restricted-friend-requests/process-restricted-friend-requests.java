
class Solution {
    private int[] parent;

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] ans = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int pu = find(u);
            int pv = find(v);

            // Already in the same group
            if (pu == pv) {
                ans[i] = true;
                continue;
            }

            boolean valid = true;

            // Check all restrictions
            for (int[] r : restrictions) {

                int px = find(r[0]);
                int py = find(r[1]);

                // Would merging these groups violate a restriction?
                if ((pu == px && pv == py) ||
                    (pu == py && pv == px)) {

                    valid = false;
                    break;
                }
            }

            ans[i] = valid;

            // Merge only if the request is valid
            if (valid) {
                parent[pu] = pv;
            }
        }

        return ans;
    }
}
