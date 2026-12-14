class Solution {
    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    public int minExtraChar(String s, String[] dictionary) {
        TrieNode root = new TrieNode();

        // put all words in trie
        for (String word : dictionary) {
            TrieNode curr = root;

            for (char c : word.toCharArray()) {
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
                // if this isn't the start of a word, leave dp[i] as is
                int letter = s.charAt(j) - 'a';
                curr = curr.children[letter];
                if (curr == null)
                    break;

                // if this is the start of a word, go to the end of the word (continue)

                // if this is the end of a word, update dp[i]
                if (curr.isEnd)
                    dp[i] = Math.min(dp[i], dp[j + 1]);
            }
        }

        return dp[0];
    }
}