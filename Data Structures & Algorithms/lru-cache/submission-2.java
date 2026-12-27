
class Node {
    int key;
    int val;
    Node prev;
    Node next;

    public Node(int key, int val, Node prev, Node next) {
        this.key = key;
        this.val = val;
        this.prev = prev;
        this.next = next;
    }
}

class LRUCache {
    Map<Integer, Node> map;
    Node head;
    Node tail;
    int size;

    public LRUCache(int capacity) {
        this.map = new HashMap<>();
        this.head = null;
        this.tail = null;
        this.size = capacity;
    }

    public int get(int key) {
        if (map.containsKey(key)) {
            Node currNode = map.get(key);

            // Move to head only if it isn't already there
            if (currNode != head) {
                Node prevNode = currNode.prev;
                Node nextNode = currNode.next;

                prevNode.next = nextNode;

                if (nextNode != null) {
                    nextNode.prev = prevNode;
                } else {
                    tail = prevNode;
                }

                currNode.next = head;
                currNode.prev = null;
                head.prev = currNode;
                head = currNode;
            }

            return currNode.val;
        }

        return -1;
    }

    public void put(int key, int value) {
        if (map.containsKey(key)) {
            Node currNode = map.get(key);
            currNode.val = value;

            // Move to head only if it isn't already there
            if (currNode != head) {
                Node prevNode = currNode.prev;
                Node nextNode = currNode.next;

                prevNode.next = nextNode;

                if (nextNode != null) {
                    nextNode.prev = prevNode;
                } else {
                    tail = prevNode;
                }

                currNode.next = head;
                currNode.prev = null;
                head.prev = currNode;
                head = currNode;
            }
        } else {
            // Evict least recently used node if full
            if (map.size() == size) {
                map.remove(tail.key);

                if (tail.prev != null) {
                    tail = tail.prev;
                    tail.next = null;
                } else {
                    // Cache had only one element
                    head = null;
                    tail = null;
                }
            }

            Node newNode = new Node(key, value, null, head);

            if (head != null) {
                head.prev = newNode;
            }

            head = newNode;

            if (tail == null) {
                tail = newNode;
            }

            map.put(key, newNode);
        }
    }
}
