public class QueueArray implements Queue {

    // private int count = 0;
    private int front = 0;
    private int back = 0;
    ArrayList obj;

    QueueArray(int size) {
        obj = new ArrayList(size);
    }

    @Override
    public void enqueue(Object value) {
        if (isFull()) {
            throw new RuntimeException("is full");
        }

        if (back < obj.size()) {
            // มีตำแหน่งนี้แล้ว → แทนที่ค่าเดิม
            obj.set(back, value);
        } else {
            // ยังไม่มี → เพิ่มใหม่
            obj.add(value);
        }

        back++;
    }

    @Override
    public Object dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        Object result = obj.get(front);
        obj.set(front, null); // ล้างค่าที่ dequeue ออกไป
        front++;
        if (front == back) { // ถ้าว่างจริง ๆ
            front = 0;
            back = 0;
        }
        return result;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        Object result = obj.get(front);
        return result;
    }

    @Override
    public int size() {
        return obj.maxSize() - front;
    }

    @Override
    public void show() {
        System.out.print("[");

        for (int i = 0; i < obj.maxSize(); i++) {
            System.out.print(i);
            System.out.print("=>");

            if (i >= back || i < front) {
                System.out.print("null");
            } else {
                System.out.print(obj.get(i));
            }
            if ((i + 1) < obj.maxSize()) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    @Override
    public boolean isEmpty() {
        return front == back;
    }

    public boolean isFull() {
        return back == obj.maxSize();
    }
}
