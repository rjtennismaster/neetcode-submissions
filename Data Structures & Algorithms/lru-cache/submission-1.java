class LRUCache {
    private class Node {
        int key, val;
        Node prev, next;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    int capacity;
    Map<Integer, Node> map = new HashMap<>();

    Node head = new Node(0, 0);
    Node tail = new Node(0, 0);

    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        // move to end, get val
        if (!map.containsKey(key))
            return -1;

        Node node = map.get(key);
        remove(node);
        addToEnd(node);
        return node.val;
    }

    public void put(int key, int value) {
        // if we're updating, update & move to end
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.val = value;
            remove(node);
            addToEnd(node);
            return;
        }
        // if capacity is full, remove lru
        if (map.size() == capacity) {
            Node lru = head.next;
            remove(lru);
            map.remove(lru.key);
        }

        // just add new node
        Node node = new Node(key, value);
        map.put(key, node);
        addToEnd(node);
    }

    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    private void addToEnd(Node node) {
        node.next = tail;
        node.prev = tail.prev;

        tail.prev.next = node;
        tail.prev = node;
    }
}
