class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int max = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    max = Math.max(max, bfs(grid, r, c));
                }
            }
        }

        return max;
    }

    private int dfs(int[][] grid, int r, int c) {
        if (Math.min(r, c) < 0 || r >= grid.length || c >= grid[0].length || grid[r][c] == 0)
            return 0;

        grid[r][c] = 0;

        return 1 + dfs(grid, r + 1, c) + dfs(grid, r - 1, c) + dfs(grid, r, c + 1)
            + dfs(grid, r, c - 1);
    }

    private int bfs(int[][] grid, int r, int c) {
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Queue<int[]> q = new ArrayDeque<>();
        grid[r][c] = 0;
        q.offer(new int[] {r, c});
        int count = 0;

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            count++;

            for (int[] dir : dirs) {
                int nr = curr[0] + dir[0];
                int nc = curr[1] + dir[1];

                if (Math.min(nr, nc) >= 0 && nr < grid.length && nc < grid[0].length
                    && grid[nr][nc] == 1) {
                    grid[nr][nc] = 0;
                    q.offer(new int[] {nr, nc});
                }
            }
        }

        return count;
    }
}
