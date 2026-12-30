class Solution {
    /*
    int[] memo;
    String s;

    public int numDecodings(String s) {
        this.s = s;
        int n = s.length();
        memo = new int[n + 1];

        Arrays.fill(memo, -1);

        return ways(n);    
    }

    private int ways(int i) {
        if (i == 0)
            return 1;
        
        if (memo[i] != -1)
            return memo[i];
        
        int res = 0;
        // take one
        if (s.charAt(i - 1) != '0')
            res += ways(i - 1);
        
        // take two
        if (i >= 2) {
            int two = Integer.parseInt(s.substring(i - 2, i));

            if (10 <= two && two <= 26)
                res += ways(i - 2);
        }

        return memo[i] = res;
    }
    */

    public int numDecodings(String s) { 
        int n = s.length();
        int[] dp = new int[n + 1];

        dp[0] = 1;

        for (int i = 1; i <= n; i++) {
            // take 1
            if (s.charAt(i - 1) != '0')
                dp[i] += dp[i - 1];
            
            // take 2
            if (i >= 2) {
                int two = Integer.parseInt(s.substring(i - 2, i));
                if (10 <= two && two <= 26)
                    dp[i] += dp[i - 2];
            }
        }

        return dp[n];
    }
}
