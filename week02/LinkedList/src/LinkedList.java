public class LinkedList implements Collection {

    private class Node {
        Object data;
        Node link;

        Node(Object d, Node l) {
            this.data = d;
            this.link = l;
        }
    }

    Node head;
    Node tail;
    int count;

    LinkedList() {
        this.head = null;
        this.tail = null;
        this.count = 0;
    }

    @Override
    public void add(Object value) {
        // head till == null
        Node NewNode = new Node(value, null);
        if (isEmpty()) {
            head = NewNode;
            tail = NewNode;
        } else {
            tail.link = NewNode;
            tail = NewNode;
        }
        count++;
    }

    @Override
    public void add(int index, Object value) {
        if (index < 0 || index > size()) {
            throw new RuntimeException("out of bound");
        }

        // กรณีเพิ่มที่ตำแหน่งท้าย
        if (index == count) {
            add(value); // ใช้เมธอด add ปกติ
            return;
        }

        // กรณีเพิ่มที่หัว
        if (index == 0) {
            Node newNode = new Node(value, head);
            head = newNode;
            if (count == 0)
                tail = newNode; // ถ้าลิสต์ว่าง ให้ tail ชี้ด้วย
            count++;
            return;
        }

        // กรณีเพิ่มตรงกลาง
        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.link;
        }

        Node newNode = new Node(value, temp.link);
        temp.link = newNode;

        // ถ้าเพิ่มก่อน tail เดิม ต้องอัปเดต tail
        if (newNode.link == null)
            tail = newNode;

        count++;
    }

    @Override
    public Object get(int index) {
        if (index >= size() || index < 0) {
            throw new RuntimeException("out of bound");
        }
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }
        return temp.data;
    }

    @Override
    public void set(int index, Object value) {
        if (index > size())
            throw new RuntimeException("out of bound");

        if (index == size())
            add(value);
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }
        temp.data = value;
    }

    @Override
    public void remove(Object value) {
        // ลบ head เท่าที่เจอ
        while (head != null && head.data.equals(value)) {
            head = head.link;
            count--;
        }
        // ถ้า list ว่างหลังจากลบ head
        if (head == null) {
            tail = null;
            return;
        }
        Node prev = head;
        Node curr = head.link;

        while (curr != null) {
            if (curr.data.equals(value)) {
                prev.link = curr.link;
                if (curr == tail)
                    tail = prev; // ถ้าลบตัวสุดท้าย
                count--;
            } else {
                prev = curr;
            }
            curr = curr.link;
        }
    }

    @Override
    public boolean find(Object value) {
        Node temp = head;
        while (temp != null) { // ✅ เช็ค temp ก่อนใช้
            if (temp.data.equals(value))
                return true;
            temp = temp.link;
        }
        return false;
    }

    @Override
    public int size() {
        return this.count;
    }

    @Override
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override
    public void show() {
        System.out.print("[");
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.link != null)
                System.out.print(", ");
            temp = temp.link;
        }
        System.out.println("]");
    }
}