import java.util.HashSet;

public class DoublyLinkedList implements Collection {

    class node {
        Object data;
        node link;
        node plink;

        node(Object d, node l, node pl) {
            data = d;
            link = l;
            plink = pl;
        }
    }

    private node head;
    private node tail;
    private int count;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
        this.count = 0;
    }

    @Override
    public void add(Object value) {
        node NewNode = new node(value, null, null);
        if (isEmpty()) {
            head = NewNode;
            tail = NewNode;
        } else {
            tail.link = NewNode;
            NewNode.plink = tail;
            tail = NewNode;
        }
        count++;
    }

    @Override
    public void add(int index, Object value) {
        if (index > size() || index < 0) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        if (index == size()) {
            add(value);
        } else if (index == 0) {
            node NewNode = new node(value, null, null);
            head.plink = NewNode;
            NewNode.link = head;
            head = NewNode;
            count++;
        } else {
            node NewNode = new node(value, null, null);
            // หา index
            node temp = head;
            for (int i = 0; i < index; i++) {
                temp = temp.link;
            }
            NewNode.link = temp;
            NewNode.plink = temp.plink;
            (temp.plink).link = NewNode;
            (temp.plink) = NewNode;
            count++;
        }
    }

    @Override
    public Object get(int index) {
        if (index >= size() || index < 0) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }
        return temp.data;
    }

    @Override
    public void set(int index, Object value) {
        if (index >= size() || index < 0) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }
        temp.data = value;
    }

    @Override
    public void remove(Object value) {
        while (find(value)) {
            if (head.data == value) {
                node temp = head;
                head = head.link;
                if (size() == 1) {
                    tail = null;
                }
                temp = null;
            } else if (tail.data == value) { // ลบ tail
                node temp = tail;
                tail = tail.plink;
                tail.link = null;
                temp.plink = null;
                temp = null;
            } else {
                for (node temp = head; temp != null; temp = temp.link) {
                    if (temp.data == value) {
                        (temp.plink).link = temp.link;
                        (temp.link).plink = temp.plink;
                        temp.link = null;
                        temp.plink = null;
                        temp = null;
                        break;
                    }
                }
            }
            count--;
        }
    }// end function remove

    public void removeIndex(int index) {
        if (index >= size() || index < 0) {
            throw new IndexOutOfBoundsException("out of bound");
        }
        // หา index
        node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }
        if (head == temp) { // ลบ head
            head = head.link;
            if (size() == 1) {
                tail = null;
            }
            temp = null;
        } else if (tail == temp) { // ลบ tail
            tail = tail.plink;
            tail.link = null;
            temp.plink = null;
            temp = null;
        } else { // ลบระหว่าง
            (temp.plink).link = temp.link;
            (temp.link).plink = temp.plink;
            temp.link = null;
            temp.plink = null;
            temp = null;
        }
        count--;
    }// end function remove

    public boolean find(Object value) {
        for (node temp = head; temp != null; temp = temp.link) {
            if (temp.data == value) {
                return true;
            }
        }
        return false;
    }

    @Override
    public int size() {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return size() == 0;
    }

    @Override
    public void show() {
        System.out.print("[");
        for (node temp = head; temp != null; temp = temp.link) {
            System.out.print(temp.data);
            if (temp.link != null) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public void show_backward() {
        System.out.print("[");
        for (node temp = tail; temp != null; temp = temp.plink) {
            System.out.print(temp.data);
            if (temp.plink != null) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
        public boolean search_sequential(Object value) {
        for (node temp = head; temp != null; temp = temp.link) {
            if (temp.data.equals(value)) {
                return true;
            }
        }
        return false;
    }

    public boolean search_binary(Object value) {
            /*
             * Binary search on a linked list. This requires the list to be sorted according
             * to the natural ordering of the stored elements (they must implement
             * Comparable). If elements are not Comparable or value is not Comparable,
             * this method returns false.
             *
             * The search works with an exclusive end boundary: [start, end)
             */
            if (head == null) return false;
            // Quick null check
            if (value == null) return false;

            // Ensure that elements are Comparable
            if (!(value instanceof Comparable)) return false;

            node start = head;
            node end = null; // exclusive

            while (start != end) {
                node mid = getMiddle(start, end);
                if (mid == null) break;

                Object midData = mid.data;
                if (midData == null) return false;

                if (midData.equals(value)) return true;

                if (!(midData instanceof Comparable)) return false;

                @SuppressWarnings("unchecked")
                Comparable<Object> cmpMid = (Comparable<Object>) midData;
                int cmp;
                try {
                    cmp = cmpMid.compareTo(value);
                } catch (ClassCastException e) {
                    // Not comparable with each other
                    return false;
                }

                if (cmp == 0) return true;
                else if (cmp < 0) {
                    // midData < value -> search right half
                    start = mid.link;
                } else {
                    // midData > value -> search left half
                    end = mid;
                }
            }
            return false;
    }

    public boolean search_hashing(Object value) {
            // Build a HashSet of elements and check contains — O(n) time, O(n) space
            HashSet<Object> set = new HashSet<>();
            for (node temp = head; temp != null; temp = temp.link) {
                set.add(temp.data);
            }
            return set.contains(value);
    }

        // Helper: returns middle node between start (inclusive) and end (exclusive)
        private node getMiddle(node start, node end) {
            if (start == null) return null;
            node slow = start;
            node fast = start;
            while (fast != end) {
                fast = fast.link;
                if (fast == end) break;
                fast = fast.link;
                slow = slow.link;
            }
            return slow;
        }
}
