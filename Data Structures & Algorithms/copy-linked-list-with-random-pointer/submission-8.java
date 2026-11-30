/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // A -> A' -> B -> B'

        for (Node c = head; c != null; c = c.next.next) {
            Node copy = new Node(c.val);
            copy.next = c.next;
            c.next = copy;
        }

        for (Node c = head; c != null; c = c.next.next) {
            Node copy = c.next;
            if (c.random != null)
                copy.random = c.random.next;
        }

        Node copyHead = head.next;

        for (Node c = head; c != null; c = c.next) {
            Node copy = c.next;
            c.next = copy.next;
            if (copy.next != null)
                copy.next = copy.next.next;
        }

        return copyHead;
    }
}
