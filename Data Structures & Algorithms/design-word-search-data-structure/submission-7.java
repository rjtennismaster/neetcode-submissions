class WordDictionary {
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;

        for (char c : word.toCharArray()) {
            int spot = c - 'a';
            if (curr.children[spot] == null) {
                curr.children[spot] = new TrieNode();
            }

            curr = curr.children[spot];
        }

        curr.isEnd = true;
    }

    public boolean search(String word) {
        return dfs(word, 0, root);
    }

    private boolean dfs(String word, int index, TrieNode letter) {
        if (index == word.length()) {
            return letter.isEnd;
        }

        char c = word.charAt(index);

        if (c == '.') {
            // check kids
            for (TrieNode kid : letter.children) {
                if (kid != null && dfs(word, index + 1, kid)) {
                    return true;
                }
            }

            return false;
        }

        TrieNode next = letter.children[c - 'a'];
        if (next == null)
            return false;

        return dfs(word, index + 1, next);
    }
}
