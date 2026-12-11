class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int i = 0;
        int j = 0;

        for (int k = 0; k < m; k++) {
            char ch = t.charAt(k);

            // Match with at most one replacement
            if (j < n && s.charAt(j) == ch) {
                j++;
            }

            // Use replacement at current position
            j = Math.max(j, i + 1);

            // Match without replacement
            if (i < n && s.charAt(i) == ch) {
                i++;
            }

            if (i == n || j == n) {
                return true;
            }
        }

        return false;
    }
}