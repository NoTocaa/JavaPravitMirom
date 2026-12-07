package Labs4_1;

public class MinStackImpl implements MinStack<Integer> {
    private static class Node {
        private final int value;
        private final int minSoFar;
        private final Node next;

        private Node(int value, int minSoFar, Node next) {
            this.value = value;
            this.minSoFar = minSoFar;
            this.next = next;
        }
    }

    private Node head;

    @Override
    public void push(Integer value) {
        int newMin = value;
        if (head != null && head.minSoFar < value) {
            newMin = head.minSoFar;
        }
        head = new Node(value, newMin, head);
    }

    @Override
    public Integer pop() {
        Node current = requireHead();
        int removedValue = current.value;
        head = current.next;
        return removedValue;
    }

    @Override
    public Integer top() {
        return requireHead().value;
    }

    @Override
    public Integer min() {
        return requireHead().minSoFar;
    }

    private Node requireHead() {
        if (head == null) {
            throw new IllegalStateException("Stack is empty");
        }
        return head;
    }
}