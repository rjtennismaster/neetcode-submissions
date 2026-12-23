class Solution {
    int rows;
    int cols;
    int[][] dirs;

    public int numIslands(char[][] grid) {
        rows = grid.length;
        cols = grid[0].length;
        dirs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        int islands = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    islands++;
                    bfs(grid, r, c);
                }
            }
        }

        return islands;
    }

    private void bfs(char[][] grid, int r, int c) {
        Queue<int[]> q = new ArrayDeque<>();
        // m
        grid[r][c] = '0';
        q.offer(new int[] {r, c});

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int[] d : dirs) {
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];

                if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && grid[nr][nc] == '1') {
                    // m kids
                    grid[nr][nc] = '0';
                    q.offer(new int[] {nr, nc});
                }
            }
        }
    }

    private void dfs(char[][] grid, int r, int c) {
        // o v
        if (Math.min(r, c) < 0 || r >= rows || c >= cols || grid[r][c] == '0')
            return;

        // m
        grid[r][c] = '0';

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            dfs(grid, nr, nc);
        }
    }
}
