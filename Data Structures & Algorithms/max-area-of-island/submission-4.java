class Solution {
    int[][] dirs;
    int rows;
    int cols;

    public int maxAreaOfIsland(int[][] grid) {
        dirs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        rows = grid.length;
        cols = grid[0].length;

        int max = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1)
                    max = Math.max(max, bfs(grid, r, c));
            }
        }

        return max;
    }

    private int bfs(int[][] grid, int r, int c) {
        Queue<int[]> q = new ArrayDeque<>();
        // e
        grid[r][c] = 0;
        q.offer(new int[] {r, c});

        int area = 0;
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            area++;
            
            // kids
            for (int[] d : dirs) {
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];

                if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && grid[nr][nc] == 1) {
                    // e
                    grid[nr][nc] = 0;
                    q.offer(new int[] {nr, nc});
                }
            }
        }

        return area;
    }

    private int dfs(int[][] grid, int r, int c) {
        // o, v
        if (Math.min(r, c) < 0 || r >= rows || c >= cols || grid[r][c] == 0)
            return 0;

        // e
        grid[r][c] = 0;

        // c
        
        int count = 0;

        for (int[] d : dirs) {
            int nr = r + d[0];
            int nc = c + d[1];

            count += dfs(grid, nr, nc);
        }

        return 1 + count;
    }
}
