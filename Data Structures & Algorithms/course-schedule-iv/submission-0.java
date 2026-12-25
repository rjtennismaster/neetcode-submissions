class Solution {
    public List<Boolean> checkIfPrerequisite(
        int numCourses, int[][] prerequisites, int[][] queries) {
        List<List<Integer>> graph = new ArrayList<>();
        // fill graph
        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for (int[] pre : prerequisites) {
            graph.get(pre[0]).add(pre[1]);
            indegree[pre[1]]++;
        }

        boolean[][] visited = new boolean[numCourses][numCourses];
        Queue<Integer> q = new ArrayDeque<>();

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        while (!q.isEmpty()) {
            int curr = q.poll();

            for (int kid : graph.get(curr)) {
                visited[curr][kid] = true;

                for (int i = 0; i < numCourses; i++) {
                    if (visited[i][curr])
                        visited[i][kid] = true;
                }

                if (--indegree[kid] == 0) {
                    q.offer(kid);
                }
            }
        }

        List<Boolean> ans = new ArrayList<>();

        for (int[] query : queries) ans.add(visited[query[0]][query[1]]);

        return ans;
    }
}