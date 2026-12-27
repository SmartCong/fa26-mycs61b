import java.util.ArrayList;
import java.util.List;

public class LinkedListDeque61B<T> implements Deque61B<T> {
    private static class Node<T> {
        private Node prev;
        private T item;
        private Node next;

        public Node(Node prev, T item, Node next) {
            this.prev = prev;
            this.item = item;
            this.next = next;
        }
    }

    private Node sentinel;
    private int size;

    public LinkedListDeque61B() {
        this.sentinel = new Node(null, null, null);
        this.sentinel.prev = this.sentinel;
        this.sentinel.next = this.sentinel;
        this.size = 0;
    }

    @Override
    public void addFirst(T x) {
        Node oldFirst = this.sentinel.next;
        Node newNode = new Node(this.sentinel, x, oldFirst);
        this.sentinel.next = newNode;
        oldFirst.prev = newNode;
        this.size += 1;
    }

    @Override
    public void addLast(T x) {
        Node oldLast = this.sentinel.prev;
        Node newNode = new Node(oldLast, x, this.sentinel);
        oldLast.next = newNode;
        this.sentinel.prev = newNode;
        this.size += 1;
    }

    @Override
    public List<T> toList() {
        List<T> returnList = new ArrayList<>();
        Node p = this.sentinel.next;
        while (p != sentinel) {
            returnList.add((T) p.item);
            p = p.next;
        }
        return returnList;
    }

    @Override
    public boolean isEmpty() {
        if (this.size == 0) {
            return true;
        }
        return false;
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public T getFirst() {
        if (this.size == 0) {
            return null;
        }
        return (T) this.sentinel.next.item;
    }

    @Override
    public T getLast() {
        if (this.size == 0) {
            return null;
        }
        return (T) this.sentinel.prev.item;
    }

    @Override
    public T removeFirst() {
        if (this.size == 0) {
            return null;
        }
        Node oldFirst = this.sentinel.next;
        T result = (T) oldFirst.item;
        Node newFirst = this.sentinel.next.next;
        this.sentinel.next = newFirst;
        newFirst.prev = this.sentinel;
        oldFirst.prev = null;
        oldFirst.next = null;
        this.size -= 1;
        return result;
    }

    @Override
    public T removeLast() {
        if (this.size == 0) {
            return null;
        }
        Node oldLast = this.sentinel.prev;
        T result = (T) oldLast.item;
        Node newLast = this.sentinel.prev.prev;
        this.sentinel.prev = newLast;
        newLast.next = this.sentinel;
        oldLast.prev = null;
        oldLast.next = null;
        this.size -= 1;
        return result;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= this.size) {
            return null;
        }
        Node p = this.sentinel.next;
        for (int i = 0; i < index; i++) {
            p = p.next;
        }
        return (T) p.item;
    }

    @Override
    public T getRecursive(int index) {
        if (index < 0 || index >= this.size) {
            return null;
        }
        Node p = this.sentinel.next;
        return getRecursiveHelper(p, index);
    }

    private T getRecursiveHelper(Node p, int index) {
        if (index == 0) {
            return (T) p.item;
        }
        return getRecursiveHelper(p.next, index - 1);
    }

    public static void main(String[] args) {
        Deque61B<Integer> lld = new LinkedListDeque61B<>();
        lld.addLast(0);   // [0]
        lld.addLast(1);   // [0, 1]
        lld.addFirst(-1); // [-1, 0, 1]
    }
}
