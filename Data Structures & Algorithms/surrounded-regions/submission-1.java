class Solution {
    int rows, cols;
    int[][] dirs;

    public void solve(char[][] board) {
        rows = board.length;
        cols = board[0].length;
        dirs = new int[][] {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};

        for (int r = 0; r < rows; r++) {
            bfs(board, r, 0);
            bfs(board, r, cols - 1);
        }

        for (int c = 0; c < cols; c++) {
            bfs(board, 0, c);
            bfs(board, rows - 1, c);
        }

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (board[r][c] == 'O')
                    board[r][c] = 'X';
                else if (board[r][c] == 'T')
                    board[r][c] = 'O';
            }
        }
    }

    private void dfs(char[][] board, int r, int c) {
        // o
        if (Math.min(r, c) < 0 || r >= rows || c >= cols || board[r][c] != 'O')
            return;

        // v
        board[r][c] = 'T';

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            dfs(board, nr, nc);
        }
    }

    private void bfs(char[][] board, int r, int c) {
        if (board[r][c] != 'O')
            return;

        Queue<int[]> q = new ArrayDeque<>();
        board[r][c] = 'T';
        q.offer(new int[] {r, c});

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int[] d : dirs) {
                int nr = d[0] + curr[0];
                int nc = d[1] + curr[1];

                if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && board[nr][nc] == 'O') {
                    board[nr][nc] = 'T';
                    q.offer(new int[] {nr, nc});
                }
            }
        }
    }
}
