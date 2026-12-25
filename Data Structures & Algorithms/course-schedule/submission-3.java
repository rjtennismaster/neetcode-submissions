class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph = new ArrayList<>();

        for (int i = 0; i < numCourses; i++) {
            graph.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];

        for (int[] pre : prerequisites) {
            graph.get(pre[1]).add(pre[0]);
            indegree[pre[0]]++;
        }

        Queue<Integer> q = new ArrayDeque<>();

        // offer the takeable courses

        for (int i = 0; i < numCourses; i++) {
            if (indegree[i] == 0)
                q.offer(i);
        }

        // take the courses
        int taken = 0;

        while (!q.isEmpty()) {
            int curr = q.poll();
            taken++;

            // kids. see if we can take any more now
            for (int kid : graph.get(curr)) {
                if (--indegree[kid] == 0)
                    q.offer(kid);
            }
        }

        return taken == numCourses;
    }
}
