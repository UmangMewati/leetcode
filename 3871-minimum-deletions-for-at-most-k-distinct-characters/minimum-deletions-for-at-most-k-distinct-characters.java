
class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        // Count frequency of each character
        for (char c : s.toCharArray()) {
            freq[c - 'a']++;
        }

        // Sort frequencies
        Arrays.sort(freq);

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int deletions = 0;

        // Remove characters with smallest frequencies
        for (int f : freq) {
            if (distinct <= k) break;

            if (f > 0) {
                deletions += f;
                distinct--;
            }
        }

        return deletions;
    }
}
