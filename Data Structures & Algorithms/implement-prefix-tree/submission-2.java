class PrefixTree {
    private TrieNode root;

    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    public PrefixTree() {
        root = new TrieNode();
    }

    public void insert(String word) {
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
        TrieNode res = findWord(word);
        return res != null && res.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findWord(prefix) != null;
    }

    private TrieNode findWord(String s) {
        TrieNode curr = root;

        for (char c : s.toCharArray()) {
            int letter = c - 'a';

            if (curr.children[letter] == null) {
                return null;
            }

            curr = curr.children[letter];
        }

        return curr;
    }
}
