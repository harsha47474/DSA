// Last updated: 11/30/2026, 7:13:55 PM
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
        HashMap<Node, Node> map = new HashMap<>();
        Node temp1 = head;
        Node deepCopy = new Node(-1);
        Node temp2 = deepCopy;

        while (temp1 != null) {
            temp2.next = new Node(temp1.val);
            temp2 = temp2.next;
            map.put(temp1, temp2);
            temp1 = temp1.next;
        }

        temp1 = head;
        temp2 = deepCopy.next;
        while (temp1 != null && temp2 != null) {
            if (temp1.random == null) {
                temp2.random = null;
                temp1 = temp1.next;
                temp2 = temp2.next;
                continue;
            }
            temp2.random = map.get(temp1.random);
            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        return deepCopy.next;
    }
}