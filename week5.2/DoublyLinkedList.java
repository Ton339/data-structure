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
        head = null;
        tail = null;
        count = 0;
    }

    @Override
    public void add(Object value) {
        node newNode = new node(value, null, null);
        if (isEmpty()) {
            head = newNode;
            tail = newNode;
        } else {
            tail.link = newNode;
            newNode.plink = tail;
            tail = newNode;
        }
        count++;
    }

    @Override
    public void add(int index, Object value) {
        if (index < 0 || index > size()) {
            throw new RuntimeException("out of bound");
        }

        if (index == 0) {
            node newNode = new node(value, head, null);
            if (head != null) {
                head.plink = newNode;
            } else {
                tail = newNode;
            }
            head = newNode;
        } else if (index == size()) {
            add(value);
            return;
        } else {
            node temp = head;
            for (int i = 0; i < index - 1; i++) {
                temp = temp.link;
            }
            node newNode = new node(value, temp.link, temp);
            temp.link.plink = newNode;
            temp.link = newNode;
        }
        count++;
    }

    @Override
    public Object get(int index) {
        if (index < 0 || index >= count) {
            throw new RuntimeException("out of bound");
        }
        node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }
        return temp.data;
    }

    @Override
    public void set(int index, Object value) {
        if (index < 0 || index >= size()) {
            throw new RuntimeException("out of bound");
        }
        node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }
        temp.data = value;
    }

    @Override
    public void remove(Object value) {
        node temp = head;
        while (temp != null) {
            if (temp.data.equals(value)) {
                if (temp == head) {
                    head = temp.link;
                    if (head != null) {
                        head.plink = null;
                    } else {
                        tail = null;
                    }
                } else if (temp == tail) {
                    tail = temp.plink;
                    if (tail != null) {
                        tail.link = null;
                    } else {
                        head = null;
                    }
                } else {
                    temp.plink.link = temp.link;
                    temp.link.plink = temp.plink;
                }
                count--;
                node nextTemp = temp.link; // Store the next node before nulling temp
                temp.link = null;
                temp.plink = null;
                temp = nextTemp;
            } else {
                temp = temp.link;
            }
        }
    }

    public void removeIndex(int index) {
        if (index < 0 || index >= size()) {
            throw new RuntimeException("out of bound");
        }
        node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.link;
        }

        if (head == temp) {
            head = temp.link;
            if (size() == 1) {
                tail = null;
            }
            temp = null;
        } else if (tail == temp) {
            tail = temp.plink;
            tail.link = null;
            temp.plink = null;
            temp = null;
        } else {
            (temp.plink).link = temp.link;
            (temp.link).plink = temp.plink;
            temp.link = null;
            temp.plink = null;
            temp = null;
        }
        count--;
    }

    @Override
    public boolean find(Object value) {
        node temp = head;
        while (temp != null) {
            if (temp.data.equals(value)) {
                return true;
            }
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
        node temp = head;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.link != null) {
                System.out.print(", ");
            }
            temp = temp.link;
        }
        System.out.println("]");
    }

    public void show_backward() {
        System.out.print("[");
        node temp = tail;
        while (temp != null) {
            System.out.print(temp.data);
            if (temp.plink != null) {
                System.out.print(", ");
            }
            temp = temp.plink;
        }
        System.out.println("]");
    }
}