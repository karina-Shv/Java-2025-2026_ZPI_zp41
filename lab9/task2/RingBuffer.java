public class RingBuffer {
    private final String[] buffer;
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public RingBuffer(int capacity) {
        buffer = new String[capacity];
    }

    public synchronized void put(String value) throws InterruptedException {
        while (size == buffer.length) {
            wait();
        }

        buffer[tail] = value;
        tail = (tail + 1) % buffer.length;
        size++;

        notifyAll();
    }

    public synchronized String take() throws InterruptedException {
        while (size == 0) {
            wait();
        }

        String val = buffer[head];
        head = (head + 1) % buffer.length;
        size--;

        notifyAll();
        return val;
    }
}
