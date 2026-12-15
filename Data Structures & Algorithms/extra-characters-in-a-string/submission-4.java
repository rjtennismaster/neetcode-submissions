class Solution {
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    public int minExtraChar(String s, String[] dictionary) {
        // place dict words in trie
        TrieNode root = new TrieNode();

        for (String w : dictionary) {
            TrieNode curr = root;

            for (char c : w.toCharArray()) {
                int letter = c - 'a';

                if (curr.children[letter] == null)
                    curr.children[letter] = new TrieNode();

                curr = curr.children[letter];
            }

            curr.isEnd = true;
        }

        int n = s.length();
        int[] dp = new int[n + 1];
        dp[n] = 0;

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = 1 + dp[i + 1];

            TrieNode curr = root;

            for (int j = i; j < n; j++) {
                int letter = s.charAt(j) - 'a';
                curr = curr.children[letter];

                if (curr == null)
                    break;

                if (curr.isEnd)
                    dp[i] = Math.min(dp[i], dp[j + 1]);
            }
        }

        return dp[0];
    }
}