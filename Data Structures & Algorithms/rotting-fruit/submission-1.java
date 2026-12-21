class Solution {
    public int orangesRotting(int[][] grid) {
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        int rows = grid.length, cols = grid[0].length;
        Queue<int[]> q = new ArrayDeque<>();
        int fresh = 0;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == 2) {
                    q.offer(new int[] {r, c});
                } else if (grid[r][c] == 1) {
                    fresh++;
                }
            }
        }

        int mins = 0;

        while (!q.isEmpty() && fresh > 0) {
            int levelSize = q.size();

            for (int i = 0; i < levelSize; i++) {
                int[] curr = q.poll();

                for (int[] dir : dirs) {
                    int nr = curr[0] + dir[0];
                    int nc = curr[1] + dir[1];

                    if (Math.min(nr, nc) >= 0 && nr < rows && nc < cols && grid[nr][nc] == 1) {
                        grid[nr][nc] = 2;
                        q.offer(new int[] {nr, nc});
                        fresh--;
                    }
                }
            }
            mins++;
        }

        return fresh == 0 ? mins : -1;
    }
}
