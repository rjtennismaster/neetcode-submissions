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
        
        // A --> A' --> B --> B'
        for (Node c = head; c != null; c = c.next.next) {
            Node copy = new Node(c.val);
            copy.next = c.next;
            c.next = copy;
        }

        // randoms
        for (Node c = head; c != null; c = c.next.next) {
            Node copy = c.next;
            if (c.random != null) {
                copy.random = c.random.next;
            }
        }

        // break lists up, return copy head
        Node copyHead = head.next;

        for (Node c = head; c != null; c = c.next) {
            Node copy = c.next;
            c.next = copy.next;
            copy.next = (copy.next != null) ? copy.next.next : null;
        }

        return copyHead;
    }
}
