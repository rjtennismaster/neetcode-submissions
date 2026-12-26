class Solution {
    int[] parent;
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n = accounts.size();
        parent = new int[n];

        for (int i = 0; i < n; i++) parent[i] = i;

        // email --> account
        Map<String, Integer> owners = new HashMap<>();

        for (int i = 0; i < n; i++) {
            List<String> acc = accounts.get(i);

            for (int j = 1; j < acc.size(); j++) {
                String email = acc.get(j);

                if (owners.containsKey(email))
                    union(i, owners.get(email));
                else
                    owners.put(email, i);
            }
        }

        // leader --> emails
        Map<Integer, List<String>> groups = new HashMap<>();

        for (String email : owners.keySet()) {
            int leader = find(owners.get(email));
            groups.computeIfAbsent(leader, k -> new ArrayList<>()).add(email);
        }

        List<List<String>> res = new ArrayList<>();

        for (int leader : groups.keySet()) {
            // sort the emails
            List<String> emails = groups.get(leader);
            Collections.sort(emails);

            // add user
            List<String> merged = new ArrayList<>();
            merged.add(accounts.get(leader).getFirst());
            merged.addAll(emails);
            res.add(merged);
        }

        return res;
    }

    private void union(int a, int b) {
        parent[find(a)] = find(b);
    }

    private int find(int x) {
        if (parent[x] != x)
            parent[x] = find(parent[x]);

        return parent[x];
    }
}