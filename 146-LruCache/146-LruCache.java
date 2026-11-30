// Last updated: 11/30/2026, 7:13:45 PM
import java.util.HashMap;

class Node { 
    int key;
    int val; 
    Node next; 
    Node prev; 

    public Node(int key, int data) { 
        this.key = key;
        this.val = data; 
        this.next = null;
        this.prev = null;
    } 
} 

class LRUCache { 
    int count; 
    int size; 
    HashMap<Integer, Node> cache; 
    Node head; 
    Node tail; 

    public LRUCache(int capacity) { 
        this.count = 0; 
        this.size = capacity; 
        this.cache = new HashMap<>(); 
        this.head = new Node(0, 0); 
        this.tail = new Node(0, 0); 
        head.next = tail; 
        tail.prev = head; 
    } 

    public int get(int key) { 
        if (!cache.containsKey(key)) {
            return -1; 
        }
        Node temp = cache.get(key); 
        remove(temp); 
        addFirst(temp); 
        return temp.val; 
    } 

    public void put(int key, int value) { 
        if (cache.containsKey(key)) {
            Node temp = cache.get(key); 
            temp.val = value; 
            remove(temp); 
            addFirst(temp); 
        } else { 
            if (count >= size) { 
                Node endNode = tail.prev; 
                cache.remove(endNode.key); 
                remove(endNode); 
                count--; 
            } 
            Node newNode = new Node(key, value); 
            addFirst(newNode); 
            cache.put(key, newNode); 
            count++; 
        } 
    } 

    public void addFirst(Node temp) { 
        temp.next = head.next; 
        head.next.prev = temp; 
        temp.prev = head; 
        head.next = temp; 
    } 

    public void remove(Node temp) { 
        temp.prev.next = temp.next; 
        temp.next.prev = temp.prev; 
    } 
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */