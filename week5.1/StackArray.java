public class StackArray implements Stack {
    int top;
    ArrayList stack_Obj;

    StackArray(int size) {
        top = -1;
        stack_Obj = new ArrayList(size);
    }

    public boolean isFull() {
        return stack_Obj.isFull();
    }

    @Override
    public void push(Object value) {
       if (isFull()) {
        throw new ArrayStoreException("is full");
       }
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
