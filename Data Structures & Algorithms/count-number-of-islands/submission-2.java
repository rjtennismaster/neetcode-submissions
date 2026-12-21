class Solution {
    public int numIslands(char[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int count = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '1') {
                    count++;
                    bfs(grid, r, c);
                }
            }
        }

        return count;
    }

    private void bfs(char[][] grid, int r, int c) {
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Queue<int[]> q = new ArrayDeque<>();
        grid[r][c] = '0';
        q.offer(new int[] {r, c});

        while (!q.isEmpty()) {
            int[] curr = q.poll();

            for (int[] dir : dirs) {
                int nr = curr[0] + dir[0];
                int nc = curr[1] + dir[1];

                if (Math.min(nr, nc) >= 0 && nr < grid.length && nc < grid[0].length
                    && grid[nr][nc] == '1') {
                    grid[nr][nc] = '0';
                    q.offer(new int[] {nr, nc});
                }
            }
        }
    }

    private void dfs(char[][] grid, int r, int c) {
        // o v
        if (Math.min(r, c) < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == '0')
            return;

        // m
        grid[r][c] = '0';

        // c
        dfs(grid, r + 1, c);
        dfs(grid, r - 1, c);
        dfs(grid, r, c + 1);
        dfs(grid, r, c - 1);
    }
}
