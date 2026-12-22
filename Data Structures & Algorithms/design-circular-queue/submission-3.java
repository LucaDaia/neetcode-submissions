class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {
        this.val = 0;
        this.next = null;
    }

    public ListNode(int val) {
        this.val = val;
        this.next = null;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class MyCircularQueue {
    public int size;
    public int currSize;
    public ListNode head;
    public ListNode tail;

    public MyCircularQueue(int k) {
        this.size = k;
        this.currSize = 0;
        this.head = null;
        this.tail = null;
    }

    public boolean enQueue(int value) {
        if (currSize == size)
            return false;

        ListNode newNode = new ListNode(value);

        if (currSize == 0) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            tail = tail.next;
            newNode.next = head;
        }

        currSize++;

        return true;
    }

    public boolean deQueue() {
        if(head == null) return false;

        if(tail == head) {
            tail = null;
            head = null;
            currSize--;
            return true;
        }

        tail.next = head.next;
        head = head.next;

        currSize--;

        return true;
    }

    public int Front() {
        if(head != null) return head.val;
        else return -1;
    }

    public int Rear() {
        if(tail != null) return tail.val;
        else return -1;
    }

    public boolean isEmpty() {
        if(currSize == 0) return true;
        else return false;
    }

    public boolean isFull() {
        if(currSize == size) return true;
        else return false;
    }
}

/**
 * Your MyCircularQueue object will be instantiated and called as such:
 * MyCircularQueue obj = new MyCircularQueue(k);
 * boolean param_1 = obj.enQueue(value);
 * boolean param_2 = obj.deQueue();
 * int param_3 = obj.Front();
 * int param_4 = obj.Rear();
 * boolean param_5 = obj.isEmpty();
 * boolean param_6 = obj.isFull();
 */