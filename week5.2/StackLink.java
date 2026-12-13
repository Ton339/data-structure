public class StackLink implements Stack {
    int top;
    DoublyLinkedList stack_Obj;

    StackLink() {
        top = -1;
        stack_Obj = new DoublyLinkedList();
    }

    @Override
    public void push(Object value) {
       stack_Obj.add(value);
       top++;
    }

    @Override
    public Object pop() {
        if (isEmpty()) {
            throw new ArrayStoreException("is empty");
        }
        Object value = stack_Obj.get(top);
        stack_Obj.removeIndex(top);
        top--;

        return value;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new ArrayStoreException("is empty");
        }

        Object value = stack_Obj.get(top);
        return value;
    }

    @Override
    public int size() {
        return stack_Obj.size();
    }

    @Override
    public void show() {
        stack_Obj.show();
    }

    @Override
    public boolean isEmpty() {
        return stack_Obj.isEmpty();

    }

}
