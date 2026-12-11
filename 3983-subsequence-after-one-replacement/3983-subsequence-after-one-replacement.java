class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n > m) {
            return false;
        }

        // pref[i]: earliest index in t matching s[0..i]
        int[] pref = new int[n];
        int tPtr = 0;
        for (int i = 0; i < n; i++) {
            while (tPtr < m && t.charAt(tPtr) != s.charAt(i)) {
                tPtr++;
            }
            if (tPtr < m) {
                pref[i] = tPtr;
                tPtr++;
            } else {
                pref[i] = -1;
            }
        }

        // suff[i]: latest index in t matching s[i..n-1]
        int[] suff = new int[n];
        tPtr = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (tPtr >= 0 && t.charAt(tPtr) != s.charAt(i)) {
                tPtr--;
            }
            if (tPtr >= 0) {
                suff[i] = tPtr;
                tPtr--;
            } else {
                suff[i] = -1;
            }
        }

        // Already a subsequence with 0 replacements
        if (pref[n - 1] != -1) {
            return true;
        }

        if (n == 1) {
            return m >= 1;
        }

        // Replace s[0]: need at least one character in t before suff[1]
        if (suff[1] > 0) {
            return true;
        }

        // Replace s[n - 1]: need at least one character in t after pref[n - 2]
        if (pref[n - 2] != -1 && pref[n - 2] < m - 1) {
            return true;
        }

        // Replace s[i] in the middle: need at least one char in t between left and right
        for (int i = 1; i < n - 1; i++) {
            int left = pref[i - 1];
            int right = suff[i + 1];
            if (left != -1 && right != -1 && left + 1 < right) {
                return true;
            }
        }

        return false;
    }
}