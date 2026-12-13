public class QueueLink implements Queue {

    DoublyLinkedList obj;

    QueueLink() {
        obj = new DoublyLinkedList();
    }

    @Override
    public void enqueue(Object value) {
        obj.add(value); // แค่ add ลง DoublyLinkedList
    }

    @Override
    public Object dequeue() {
        Object result = peek();
        obj.removeIndex(0);
        return result;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new RuntimeException("is empty");
        }
        return obj.get(0);

    }

    @Override
    public int size() {
        return obj.size();
    }

    @Override
    public void show() {
        obj.show();
    }

    @Override
    public boolean isEmpty() {
        return obj.isEmpty();
    }

}
