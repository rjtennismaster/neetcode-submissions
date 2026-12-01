class LRUCache {
    // key --> Node(key, val)
    private class Node {
        int key, value;
        Node prev, next;

        Node(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }

    Map<Integer, Node> map = new HashMap<>();
    Node head = new Node(0, 0);
    Node tail = new Node(0, 0);
    int capacity;
    public LRUCache(int capacity) {
        this.capacity = capacity;
        head.next = tail;
        tail.prev = head;
    }
    
    public int get(int key) {
        // get, remove, add
        if (!map.containsKey(key)) return -1;
        Node node = map.get(key);
        remove(node);
        addToBack(node);

        return node.value;
    }
    
    public void put(int key, int value) {
        // if exists, update val, stop
        if (map.containsKey(key)) {
            Node node = map.get(key);
            node.value = value;
            remove(node);
            addToBack(node);
            return;
        }
        // if full, get lru
        if (map.size() == capacity) {
            Node lru = head.next;
            remove(lru);
            map.remove(lru.key);
        }
        // add
        Node node = new Node(key, value);
        map.put(key, node);
        addToBack(node);
    }

    private void addToBack(Node node) {
        node.next = tail;
        node.prev = tail.prev;

        tail.prev.next = node;
        tail.prev = node;
    }

    private void remove(Node node) {
        node.next.prev = node.prev;
        node.prev.next = node.next;
    }
}
