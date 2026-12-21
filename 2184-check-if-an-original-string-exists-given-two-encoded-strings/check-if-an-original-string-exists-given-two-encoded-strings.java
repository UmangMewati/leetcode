
class Solution {
    private Boolean[][][] memo;

    public boolean possiblyEquals(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        // Difference can range from -9999 to 9999.
        // Using a HashMap-based memo avoids allocating a huge 3D array.
        return dfs(s1, s2, 0, 0, 0, new HashSet<>());
    }

    private boolean dfs(String s1, String s2, int i, int j,
                        int diff, Set<String> visited) {

        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        String key = i + "," + j + "," + diff;

        if (visited.contains(key)) {
            return false;
        }

        visited.add(key);

        // Parse numbers from s1.
        int num = 0;

        for (int k = i; k < s1.length() && k < i + 3; k++) {
            if (!Character.isDigit(s1.charAt(k))) {
                break;
            }

            num = num * 10 + (s1.charAt(k) - '0');

            if (dfs(s1, s2, k + 1, j, diff + num, visited)) {
                return true;
            }
        }

        // Parse numbers from s2.
        num = 0;

        for (int k = j; k < s2.length() && k < j + 3; k++) {
            if (!Character.isDigit(s2.charAt(k))) {
                break;
            }

            num = num * 10 + (s2.charAt(k) - '0');

            if (dfs(s1, s2, i, k + 1, diff - num, visited)) {
                return true;
            }
        }

        // If s1 has extra unmatched characters,
        // consume one literal character from s2.
        if (diff > 0 && j < s2.length()
                && Character.isLetter(s2.charAt(j))) {

            if (dfs(s1, s2, i, j + 1, diff - 1, visited)) {
                return true;
            }
        }

        // If s2 has extra unmatched characters,
        // consume one literal character from s1.
        if (diff < 0 && i < s1.length()
                && Character.isLetter(s1.charAt(i))) {

            if (dfs(s1, s2, i + 1, j, diff + 1, visited)) {
                return true;
            }
        }

        // Both characters are letters.
        // They must match when there are no unmatched characters.
        if (diff == 0 && i < s1.length() && j < s2.length()
                && Character.isLetter(s1.charAt(i))
                && Character.isLetter(s2.charAt(j))
                && s1.charAt(i) == s2.charAt(j)) {

            if (dfs(s1, s2, i + 1, j + 1, 0, visited)) {
                return true;
            }
        }

        return false;
    }
}
