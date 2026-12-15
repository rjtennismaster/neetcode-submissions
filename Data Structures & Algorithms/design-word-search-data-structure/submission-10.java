class WordDictionary {
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    TrieNode root;
    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;

        for (char c : word.toCharArray()) {
            int letter = c - 'a';

            if (curr.children[letter] == null)
                curr.children[letter] = new TrieNode();

            curr = curr.children[letter];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int idx, TrieNode curr) {
        if (idx == word.length())
            return curr.isEnd;

        char c = word.charAt(idx);

        if (c == '.') {
            // try kids
            for (TrieNode kid : curr.children) {
                if (kid != null && dfs(word, idx + 1, kid))
                    return true;
            }
            return false;
        }

        TrieNode next = curr.children[c - 'a'];
        if (next == null)
            return false;

        return dfs(word, idx + 1, next);
    }
}
