class WordDictionary {
    private class TrieNode {
        TrieNode[] kids = new TrieNode[26];
        boolean isEnd = false;
    }

    private TrieNode root;

    public WordDictionary() {
        root = new TrieNode();
    }

    public void addWord(String word) {
        TrieNode curr = root;

        for (char c : word.toCharArray()) {
            int letter = c - 'a';

            if (curr.kids[letter] == null) {
                curr.kids[letter] = new TrieNode();
            }

            curr = curr.kids[letter];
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
            // check letter's kids

            for (TrieNode kid : letter.kids) {
                if (kid != null && dfs(word, index + 1, kid)) {
                    return true;
                }
            }

            return false;
        }

        TrieNode next = letter.kids[c - 'a'];

        if (next == null) {
            return false;
        }

        return dfs(word, index + 1, next);
    }
}
