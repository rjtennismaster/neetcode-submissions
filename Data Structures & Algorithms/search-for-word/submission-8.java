class Solution {
    public boolean exist(char[][] board, String word) {
        for (int r = 0; r < board.length; r++) {
            for (int c = 0; c < board[0].length; c++) {
                if (backtrack(board, word, 0, r, c))
                    return true;
            }
        }

        return false;
    }

    private boolean backtrack(char[][] board, String word, int idx, int r, int c) {
        if (idx == word.length())
            return true;

        if (r < 0 || c < 0 || r >= board.length || c >= board[0].length
            || board[r][c] != word.charAt(idx))
            return false;

        char saved = board[r][c];
        board[r][c] = '#';

        boolean found = backtrack(board, word, idx + 1, r + 1, c)
            || backtrack(board, word, idx + 1, r - 1, c)
            || backtrack(board, word, idx + 1, r, c + 1)
            || backtrack(board, word, idx + 1, r, c - 1);

        board[r][c] = saved;

        return found;
    }
}
