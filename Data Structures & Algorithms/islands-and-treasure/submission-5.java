class Solution {
    public void islandsAndTreasure(int[][] grid) {
        final int INF = Integer.MAX_VALUE;
        int[][] dirs = new int[][] {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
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

            for (int[] d : dirs) {
                int nr = curr[0] + d[0];
                int nc = curr[1] + d[1];

                if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && grid[nr][nc] == INF) {
                    // e
                    grid[nr][nc] = grid[curr[0]][curr[1]] + 1;
                    q.offer(new int[] {nr, nc});
                }
            }
        }
    }
}
