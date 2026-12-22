import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Collect positive frequencies
        List<Integer> counts = new ArrayList<>();
        for (int f : freq) {
            if (f > 0) {
                counts.add(f);
            }
        }

        int distinct = counts.size();
        if (distinct <= k) {
            return 0;
        }

        // Remove the (distinct - k) least frequent characters
        Collections.sort(counts);
        int deletions = 0;
        int toRemove = distinct - k;
        for (int i = 0; i < toRemove; i++) {
            deletions += counts.get(i);
        }

        return deletions;
    }
}