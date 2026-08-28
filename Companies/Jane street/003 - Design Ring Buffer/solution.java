import java.util.*;

class RingBuffer {
    private final int capacity;
    private final char[] buffer;
    private int writePos;
    private int readPos;

    public RingBuffer(int capacity) {
        this.capacity = capacity;
        this.buffer = new char[capacity];
        Arrays.fill(this.buffer, '\0');
        this.writePos = 0;
        this.readPos = 0;
    }

    public void write(String data) {
        for (int i = 0; i < data.length(); i++) {
            buffer[writePos] = data.charAt(i);
            writePos = (writePos + 1) % capacity;
        }
    }

    public String read(int length) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(buffer[readPos]);
            readPos = (readPos + 1) % capacity;
        }
        return sb.toString();
    }
}
