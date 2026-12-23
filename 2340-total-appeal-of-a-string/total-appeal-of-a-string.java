
class Solution {
    public long appealSum(String s) {
        long total = 0;
        long appeal = 0;

        int[] last = new int[26];
        java.util.Arrays.fill(last, -1);

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            appeal += i - last[ch];
            total += appeal;

            last[ch] = i;
        }

        return total;
    }
}
