class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int[][] dirs = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};
        final int INF = Integer.MAX_VALUE;
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 0)
                    q.offer(new int[] {r, c});
            }
        }

        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0];
            int c = curr[1];

            for (int[] dir : dirs) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && grid[nr][nc] == INF) {
                    grid[nr][nc] = grid[r][c] + 1;
                    q.offer(new int[] {nr, nc});
                }
            }
        }
    }
}
