class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int maxA = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 1) {
                    maxA = Math.max(maxA, bfs(grid, r, c));
                }
            }
        }

        return maxA;
    }

    private int bfs(int[][] grid, int r, int c) {
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Queue<int[]> q = new ArrayDeque<>();
        grid[r][c] = 0;
        q.offer(new int[] {r, c});
        int area = 0;

        while (!q.isEmpty()) {
            int[] curr = q.poll(); // [r, c]
            area++;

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

        return area;
    }
}
