class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> visited = new HashSet<>(List.of(deadends));

        if (visited.contains("0000"))
            return -1;

        Queue<String> q = new ArrayDeque<>();
        visited.add("0000");
        q.offer("0000");

        int turns = 0;

        while (!q.isEmpty()) {
            int levelSize = q.size();
            for (int i = 0; i < levelSize; i++) {
                String curr = q.poll();

                if (curr.equals(target))
                    return turns;

                for (String nei : neighbors(curr)) {
                    if (visited.add(nei))
                        q.offer(nei);
                }
            }
            turns++;
        }

        return -1;
    }

    private List<String> neighbors(String curr) {
        List<String> res = new ArrayList<>();
        char[] chars = curr.toCharArray();

        for (int i = 0; i < chars.length; i++) {
            char orig = chars[i];
            int digit = chars[i] - '0';
            chars[i] = (char) ((digit + 1) % 10 + '0');
            res.add(new String(chars));

            chars[i] = (char) ((digit + 9) % 10 + '0');
            res.add(new String(chars));

            chars[i] = orig;
        }

        return res;
    }
}