class Solution {
    /*
    public int countSubstrings(String s) {
        int res = 0;

        for (int i = 0; i < s.length(); i++) {
            res += expand(s, i, i);
            res += expand(s, i, i + 1);
        }

        return res;
    }

    private int expand(String s, int l, int r) {
        int count = 0;

        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
            count++;
        }

        return count;
    }
    */

    public int countSubstrings(String s) {
        int n = s.length();
        boolean[][] dp = new boolean[n][n];
        int res = 0;

        for (int l = n - 1; l >= 0; l--) {
            for (int r = l; r < n; r++) {
                if (s.charAt(l) != s.charAt(r))
                    continue;
                
                int len = r - l + 1;

                if (len <= 3 || dp[l + 1][r - 1]) {
                    res++;
                    dp[l][r] = true;
                }
            }
        }

        return res;
    }
}
