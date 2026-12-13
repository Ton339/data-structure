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
        System.out.print("[ ");
        if (!isEmpty()) {
            for (int i = 0; i < size(); i++) {
                System.out.print(i + "=>" + arry[i]);
                if (i < size() - 1) {
                    System.out.print(", ");
                } else {
                    System.out.print(" ");
                }
            }
        }
        System.out.println("]");
    }

    public void sort_insertion() {
        Object temp;
        int i, j;
        for (i = 1; i <= size() - 1; i++) {
            temp = arry[i];
            j = i - 1;
            while ((j >= 0) && (Integer.parseInt(arry[j].toString()) > Integer.parseInt(temp.toString()))) {
                arry[j + 1] = arry[j];
                j--;
            }
            arry[j + 1] = temp;
        }
    }

    public void sort_selection() {
        Object temp;
        int i, j, min;
        for (i = 0; i < size() - 1; i++) {
            min = i;
            for (j = i + 1; j < size(); j++) {
                if (Integer.parseInt(arry[j].toString()) < Integer.parseInt(arry[min].toString())) {
                    min = j;
                }

            }
            if (min != i) {
                temp = arry[i];
                arry[i] = arry[min];
                arry[min] = temp;
            }
        }
    }

    public void sort_bubble() {
        for (int i = 0; i < size() - 1; i++) {
            for (int j = 0; j < size() - 1 - i; j++) {
                // ถ้าเค้กชิ้นปัจจุบันมีแคลอรี่น้อยกว่าชิ้นถัดไป ให้สลับตำแหน่ง
                if (Integer.parseInt(arry[j].toString()) > Integer.parseInt(arry[j + 1].toString())) {
                    Object temporary = arry[j];
                    arry[j] = arry[j + 1];
                    arry[j + 1] = temporary;
                }
            }
        }
    }

    public void sort_shell() {
        int gap = size() / 2;
        while (gap > 0) {
            for (int i = gap; i < size(); i++) {
                Object temp = arry[i];
                int j = i;
                while (j >= gap && Integer.parseInt(arry[j - gap].toString()) > Integer.parseInt(temp.toString())) {
                    arry[j] = arry[j - gap];
                    j -= gap;
                }
                arry[j] = temp;
            }
            gap /= 2;
        }
    }

    public void sort_merge() {
        if (size() > 1) {
            mergeSort(0, size() - 1);
        }
    }

    private void mergeSort(int left, int right) {
        if (left < right) {
            int mid = (left + right) / 2;
            mergeSort(left, mid);
            mergeSort(mid + 1, right);
            merge(left, mid, right);
        }
    }

    private void merge(int left, int mid, int right) {
        int n1 = mid - left + 1;
        int n2 = right - mid;

        Object[] L = new Object[n1];
        Object[] R = new Object[n2];

        for (int i = 0; i < n1; i++) {
            L[i] = arry[left + i];
        }
        for (int j = 0; j < n2; j++) {
            R[j] = arry[mid + 1 + j];
        }

        int i = 0, j = 0, k = left;
        while (i < n1 && j < n2) {
            if (Integer.parseInt(L[i].toString()) <= Integer.parseInt(R[j].toString())) {
                arry[k++] = L[i++];
            } else {
                arry[k++] = R[j++];
            }
        }
        while (i < n1) {
            arry[k++] = L[i++];
        }
        while (j < n2) {
            arry[k++] = R[j++];
        }
    }

    public void sort_quick() {
        if (size() > 1) {
            quickSort(0, size() - 1);
        }
    }

    private void quickSort(int low, int high) {
        if (low < high) {
            int pi = partition(low, high);
            quickSort(low, pi - 1);
            quickSort(pi + 1, high);
        }
    }

    private int partition(int low, int high) {
        Object pivot = arry[high]; // ใช้ตัวท้ายเป็น pivot
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (Integer.parseInt(arry[j].toString()) <= Integer.parseInt(pivot.toString())) {
                i++;
                Object temp = arry[i];
                arry[i] = arry[j];
                arry[j] = temp;
            }
        }

        Object temp = arry[i + 1];
        arry[i + 1] = arry[high];
        arry[high] = temp;

        return i + 1;
    }
}