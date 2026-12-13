public class hash {
    DoublyLinkedList[] bucket;
    int size;

    hash(int size) {
        this.size = size;
        bucket = new DoublyLinkedList[size];
        for (int i = 0; i < size; i++) {
            bucket[i] = new DoublyLinkedList();
        }
    }

    void insert(Object value) {
        int index = Integer.parseInt(value.toString()) % size;
        if (!bucket[index].find(value)) {
            bucket[index].add(value);
        }
    }

    void delete(Object value) {
        int index = hash_function(value);
        if (index != -1) {
            bucket[index].remove(value);
        } else {
            throw new RuntimeException("not found");
        }
    }

    int hash_function(Object value) {
        int index = Integer.parseInt(value.toString()) % size;
        if (bucket[index].find(value)) {
            return index;
        } else {
            return -1;
        }
    }

    boolean search(Object value) {
        int index = hash_function(value);
        return bucket[index].find(value);
    }
}
