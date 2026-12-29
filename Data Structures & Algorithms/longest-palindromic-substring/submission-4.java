class Solution {
    int start;
    int maxLen;

    /*
    public String longestPalindrome(String s) {
        start = 0;
        maxLen = 0;

        // expand from mids
        for (int i = 0; i < s.length(); i++) {
            expand(s, i, i); // odds
            expand(s, i, i + 1); // evens
        }

        return s.substring(start, start + maxLen);
    }

    private void expand(String s, int l, int r) {
        int n = s.length();
        while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }

        int len = r - l - 1;

        if (len > maxLen) {
            maxLen = len;
            start = l + 1;
        }
    }
    */

    public String longestPalindrome(String s) {
        start = 0;
        maxLen = 1;
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        // dp[i] = outsides equal && dp[l + 1][r - 1] = true

        for (int l = n - 1; l >= 0; l--) {
            for (int r = l; r < n; r++) {
                if (s.charAt(l) != s.charAt(r))
                    continue;

                int len = r - l + 1;

                if (len <= 3 || dp[l + 1][r - 1]) {
                    dp[l][r] = true;

                    if (len > maxLen) {
                        maxLen = len;
                        start = l;
                    }
                }
            }
        }

        return s.substring(start, start + maxLen);
    }
}
