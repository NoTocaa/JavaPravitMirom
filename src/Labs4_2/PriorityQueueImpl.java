package Labs4_2;
import java.util.Arrays;

public class PriorityQueueImpl implements PriorityQueue<Integer> {
    private static final int MAX_COMMANDS = 100_000;

    private static class Entry {
        private final int operation;
        private int value;

        private Entry(int operation, int value) {
            this.operation = operation;
            this.value = value;
        }
    }

    private final Entry[] heap = new Entry[MAX_COMMANDS];
    private final int[] positions = new int[MAX_COMMANDS + 1];

    private int size;
    private int insertionCount;
    private int lastRemovedOperation;

    public PriorityQueueImpl() {
        Arrays.fill(positions, -1);
    }

    @Override
    public void enqueue(Integer value) {
        insertionCount++;
        int position = size;
        heap[position] = new Entry(insertionCount, value);
        positions[insertionCount] = position;
        size++;

        siftUp(position);
    }

    @Override
    public Integer dequeueMax() {
        if (size == 0) {
            return null;
        }

        Entry maximum = heap[0];
        lastRemovedOperation = maximum.operation;
        positions[maximum.operation] = -1;

        int lastPosition = size - 1;
        Entry last = heap[lastPosition];
        heap[lastPosition] = null;
        size--;

        if (size > 0) {
            heap[0] = last;
            positions[last.operation] = 0;
            siftDown(0);
        }

        return maximum.value;
    }

    @Override
    public void increment(long operation, Integer addition) {
        if (operation < 1 || operation > insertionCount) {
            return;
        }

        int position = positions[(int) operation];
        if (position == -1) {
            return;
        }

        Entry entry = heap[position];
        int oldValue = entry.value;
        entry.value = oldValue + addition;

        if (entry.value > oldValue) {
            siftUp(position);
        } else if (entry.value < oldValue) {
            siftDown(position);
        }
    }

    int getLastRemovedOperation() {
        return lastRemovedOperation;
    }

    private void siftUp(int position) {
        while (position > 0) {
            int parent = (position - 1) / 2;

            if (heap[parent].value >= heap[position].value) {
                break;
            }

            swap(position, parent);
            position = parent;
        }
    }

    private void siftDown(int position) {
        while (true) {
            int left = 2 * position + 1;
            if (left >= size) {
                break;
            }

            int right = left + 1;
            int largerChild = left;

            if (right < size && heap[right].value > heap[left].value) {
                largerChild = right;
            }

            if (heap[position].value >= heap[largerChild].value) {
                break;
            }

            swap(position, largerChild);
            position = largerChild;
        }
    }

    private void swap(int first, int second) {
        Entry temporary = heap[first];
        heap[first] = heap[second];
        heap[second] = temporary;

        positions[heap[first].operation] = first;
        positions[heap[second].operation] = second;
    }
}