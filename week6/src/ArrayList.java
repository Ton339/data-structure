public class ArrayList implements Collection {

    private int capacity;
    private int count;
    private Object[] arry;

    ArrayList(int size_arr) {
        this.capacity = size_arr;
        this.count = 0;
        this.arry = new Object[this.capacity];

    }

    @Override
    public void add(Object value) {
        if (isFull()) {
            throw new RuntimeException("Array Out of Bounds");
        }
        arry[count] = value;
        count = count + 1;
    }

    @Override
    public void add(int index, Object value) {
        if (isFull() || index > count || index < 0) {
            throw new RuntimeException("Array Out of Bounds");
        }
        for (int i = count; i > index; i--) {
            arry[i] = arry[i - 1];
        }
        arry[index] = value;
        count++;
    }

    @Override
    public Object get(int index) {
        if (index >= this.capacity || index >= this.count || index < 0) {
            throw new RuntimeException("Array Out of Bounds");
        }
        return arry[index];
    }

    @Override
    public void set(int index, Object value) {
        if (index >= this.capacity || index >= this.count || index < 0) {
            throw new RuntimeException("Array Out of Bounds");
        }
        arry[index] = value;
    }

    @Override
    public void remove(Object value) {
        while (find(value)) {
            int i = indexOf(value);
            for (; i < count - 1; i++) {
                arry[i] = arry[i + 1];
            }
            arry[count - 1] = null;
            count--;
        }
    }

    public void removeIndex(int index) {
        if (index > count - 1 || index < 0) {
            throw new RuntimeException("Array Out of Bounds");
        }
        for (int i = index; i < count - 1; i++) {
            arry[i] = arry[i + 1];
        }
        arry[count - 1] = null;
        count--;
    }

    @Override
    public boolean find(Object value) {
        // เจอ retrun T
        return indexOf(value) != -1;
    }

    public int indexOf(Object value) {
        int i = 0;
        while (i < size()) {
            if (arry[i] == value) {
                return i;
            }
            i++;
        }
        return -1;
    }

    @Override
    public void show() {
        System.out.print("[");

        for (int i = 0; i < maxSize(); i++) {
            System.out.print(i);
            System.out.print("=>");
            System.out.print(arry[i]);
            if ((i + 1) < maxSize()) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    @Override
    public int size() {
        return this.count;
    }

    public int maxSize() {
        return this.capacity;
    }

    @Override
    public boolean isEmpty() {
        return this.count == 0;
    }

    public boolean isFull() {
        return this.count >= this.capacity;
    }
}