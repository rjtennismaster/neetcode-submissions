class PrefixTree {
    private class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isEnd = false;
    }

    TrieNode root;
    public PrefixTree() {
         root = new TrieNode();
    }

    private TrieNode findWord(String word) {
        TrieNode curr = root;

        for (char c : word.toCharArray()) {
            int letter = c - 'a';

            if (curr.children[letter] == null)
                return null;
            
            curr = curr.children[letter];
        }

        return curr;
    }

    public void insert(String word) {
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
        TrieNode res = findWord(word);
        return res != null && res.isEnd;
    }

    public boolean startsWith(String prefix) {
        return findWord(prefix) != null;
    }
}
