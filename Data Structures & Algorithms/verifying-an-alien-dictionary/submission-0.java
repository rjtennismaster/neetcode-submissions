class Solution {
    public boolean isAlienSorted(String[] words, String order) {
        int[] rank = new int[26];

        for (int i = 0; i < order.length(); i++) {
            rank[order.charAt(i) - 'a'] = i;
        }

        // compare i to i + 1
        for (int i = 0; i < words.length - 1; i++) {
            if (!isInOrder(words[i], words[i + 1], rank))
                return false;
        }

        return true;
    }

    private boolean isInOrder(String w1, String w2, int[] rank) {
        int len = Math.min(w1.length(), w2.length());

        for (int j = 0; j < len; j++) {
            char a = w1.charAt(j);
            char b = w2.charAt(j);

            if (a != b)
                return rank[a - 'a'] < rank[b - 'a'];
        }

        return w1.length() <= w2.length();
    }
}