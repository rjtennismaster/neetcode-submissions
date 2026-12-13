class WordDictionary {
    class TrieNode {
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
            if (curr.children[letter] == null) {
                curr.children[letter] = new TrieNode();
            }

            curr = curr.children[letter];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, root, 0);
    }

    private boolean dfs(String word, TrieNode node, int idx) {
        if (idx == word.length())
            return node.isEnd;
        
        char c = word.charAt(idx);

        if (c == '.') {
            for (TrieNode kid : node.children) {
                if (kid != null && dfs(word, kid, idx + 1))
                    return true;
            }

            return false;
        }

        TrieNode next = node.children[c - 'a'];
        if (next == null)
            return false;

        return dfs(word, next, idx + 1);
    }
}
