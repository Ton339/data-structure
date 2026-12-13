public class QueueCircleArray implements Queue {
    private Object[] obj;
    private int front;
    private int back;
    private int count;

    public QueueCircleArray(int size) {
        obj = new Object[size];
        front = 0;
        back = 0;
        count = 0;
    }

    @Override
    public void enqueue(Object value) {
        if (isFull()) {
            throw new RuntimeException("is full");
        }
        obj[back] = value;
        back = (back + 1) % obj.length;
        count++;
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        Object value = obj[front];
        obj[front] = null;
        front = (front + 1) % obj.length;
        count--;
        return value;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        return obj[front];
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public void show() {
        System.out.print("[");
        for (int i = 0; i < obj.length; i++) {
            System.out.print(i + "=>" + obj[i]);
            if (i < obj.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    @Override
    public boolean isEmpty() {
        return count == 0; // ✅ ใช้ count ตรวจสอบแทน front == -1
    }


    public boolean isFull() {
        return count == obj.length; // ✅ ใช้ count ตรวจสอบเต็มง่ายกว่า
    }
}