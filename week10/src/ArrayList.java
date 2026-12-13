public class ArrayList implements Collection {
    private int capacity;
    private int count;
    private Object[] arry;

    public ArrayList(int size) {
        arry = new Object[size];
        capacity = size;
        count = 0;
    }

    @Override
    public void add(Object value) {
        if (!isFull()) {
            add(count, value);
        } else {
            throw new RuntimeException("is full");
        }
    }

    @Override
    public void add(int index, Object value) {
        if (index == count) {
            arry[index] = value;
        } else if (index < count) {
            for (int i = count; i > index; i--) {
                arry[i] = arry[i - 1];
            }
            arry[index] = value;
        } else {
            throw new RuntimeException("out of bounds");
        }
        count++;
    }

    @Override
    public Object get(int index) {
        if (index < count) {
            return arry[index];
        } else {
            throw new RuntimeException("not found");
        }
    }

    @Override
    public void set(int index, Object value) {
        if (index < count) {
            arry[index] = value;
        } else {
            throw new RuntimeException("not found");
        }
    }

    @Override
    public void remove(Object value) {
        if (indexOf(value) == -1) {
            throw new RuntimeException("not found");
        }
        Object[] temp_arry = new Object[capacity];
        int temp_count = 0;
        for (int i = 0; i < capacity; i++) {
            if (arry[i] != value) {
                temp_arry[temp_count++] = arry[i];
            } else {
                count--;
            }
        }
        arry = temp_arry;
    }

    public int indexOf(Object value) {
        for (int i = 0; i < count; i++) {
            if (arry[i] == value) {
                return i;
            }
        }
        return -1;
    }

    @Override
    public int size() {
        return count;
    }

    public int max_size() {
        return capacity;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count >= capacity;
    }

    @Override
    public void show() {
        System.out.print("[");
        if (!isEmpty())
            for (int i = 0; i < max_size(); i++) {
                if (i == 0) {
                    System.out.print(" ");
                }
                System.out.print(i);
                System.out.print("=>");
                System.out.print(arry[i]);
                if (i < max_size() - 1) {
                    System.out.print(", ");
                } else {
                    System.out.print(" ");
                }
            }
        System.out.println("]");
    }

    public boolean search_sequential(String value) {
        for (int i = 0; i < arry.length; i++) {
            if (arry[i] != null && arry[i].equals(value)) {
                return true;
            }
        }
        return false;
    }

    public boolean search_binary(String target) {
        int low = 0, high = arry.length - 1;
        while (low <= high) {
            int mid = (low + high) / 2;
            if (arry[mid] == target)
                return true; // เจอ
            else if (Integer.parseInt(target) < Integer.parseInt(arry[mid].toString()))
                high = mid - 1;
            else
                low = mid + 1;
        }
        return false; // ไม่เจอ
    }

    public boolean search_hashing(String value) {
        hash h = new hash(capacity);
        for (int i = 0; i < count; i++) {
            h.insert(arry[i]);
        }
        return h.search(value);
    }

}
