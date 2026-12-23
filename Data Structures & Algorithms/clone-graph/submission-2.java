/*
Definition for a Node.
class Node {
    public int val;
    public List<Node> neighbors;
    public Node() {
        val = 0;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val) {
        val = _val;
        neighbors = new ArrayList<Node>();
    }
    public Node(int _val, ArrayList<Node> _neighbors) {
        val = _val;
        neighbors = _neighbors;
    }
}
*/

class Solution {
    Map<Node, Node> clones = new HashMap<>();

    /*
    public Node cloneGraph(Node node) {
        if (node == null)
            return null;
        // o v
        if (clones.containsKey(node))
            return clones.get(node);

        // e
        Node copy = new Node(node.val);
        clones.put(node, copy);

        for (Node nei : node.neighbors)
            copy.neighbors.add(cloneGraph(nei));

        return copy;
    }
    */

    public Node cloneGraph(Node node) {
        if (node == null)
            return null;

        Queue<Node> q = new ArrayDeque<>();
        // e
        Node copy = new Node(node.val);
        clones.put(node, copy);
        q.offer(node);

        while (!q.isEmpty()) {
            Node curr = q.poll();

            // kids
            for (Node nei : curr.neighbors) {
                if (!clones.containsKey(nei)) {
                    clones.put(nei, new Node(nei.val));
                    q.offer(nei);
                }

                clones.get(curr).neighbors.add(clones.get(nei));
            }
        }

        return clones.get(node);
    }
}