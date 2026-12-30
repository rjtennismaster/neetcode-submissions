class Solution {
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
}
