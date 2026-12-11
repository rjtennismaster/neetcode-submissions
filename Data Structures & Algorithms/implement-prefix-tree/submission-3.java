class PrefixTree {
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    TrieNode root;
    public PrefixTree() {
         root = new TrieNode();
    }

    public void insert(String word) {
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

    private TrieNode findWord(String word) {
        TrieNode curr = root;
        for (char c : word.toCharArray()) {
            int spot = c - 'a';
            if (curr.children[spot] == null) {
                return null;
            }

            curr = curr.children[spot];
        }

        return curr;
    }

    public boolean search(String word) {
        TrieNode res = findWord(word);

        return res != null && res.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findWord(prefix) != null;
    }
}
