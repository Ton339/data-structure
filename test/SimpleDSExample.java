import java.util.*; // ใช้ ArrayList, LinkedList, Stack, Queue

public class SimpleDSExample {
    public static void main(String[] args) {
        // ---------------- ArrayList ----------------
        // Dynamic Array ขยายอัตโนมัติ
        ArrayList<String> arrList = new ArrayList<>();

        arrList.add("A"); // เพิ่ม element ท้าย → [A]
        arrList.add("B"); // [A, B]
        arrList.add(1, "C"); // เพิ่ม element ที่ index 1 → [A, C, B]
        System.out.println("ArrayList: " + arrList);

        arrList.remove("C"); // ลบ element ตัวแรกที่เจอ → [A, B]
        arrList.remove(0);   // ลบ index 0 → [B]

        System.out.println("Contains B? " + arrList.contains("B")); // true
        System.out.println("Get index 0: " + arrList.get(0));      // B
        System.out.println("Size: " + arrList.size());             // 1

        arrList.clear(); // ลบทั้งหมด → []

        // ---------------- LinkedList ----------------
        // Doubly Linked List, เพิ่ม/ลบหัวท้ายเร็ว
        LinkedList<Integer> linkedList = new LinkedList<>();

        linkedList.add(10);        // เพิ่มท้าย → [10]
        linkedList.addFirst(5);    // เพิ่มหัว → [5, 10]
        linkedList.addLast(20);    // เพิ่มท้าย → [5, 10, 20]
        linkedList.add(1, 7);      // เพิ่ม index 1 → [5, 7, 10, 20]

        System.out.println("LinkedList: " + linkedList);

        linkedList.removeFirst();  // ลบหัว → [7, 10, 20]
        linkedList.removeLast();   // ลบท้าย → [7, 10]
        linkedList.remove(0);      // ลบ index 0 → [10]

        System.out.println("LinkedList peekFirst: " + linkedList.peekFirst()); // 10
        System.out.println("LinkedList peekLast: " + linkedList.peekLast());   // 10

        // ---------------- Stack ----------------
        // LIFO (Last In First Out)
        Stack<String> stack = new Stack<>();
        stack.push("X"); // เพิ่มบนสุด → [X]
        stack.push("Y"); // [X, Y]
        stack.push("Z"); // [X, Y, Z]

        System.out.println("Stack: " + stack);
        System.out.println("Stack pop: " + stack.pop()); // เอาตัวบนสุดออก → Z
        System.out.println("Stack peek: " + stack.peek()); // ดูตัวบนสุด → Y
        System.out.println("Stack empty? " + stack.isEmpty()); // false

        stack.clear(); // ลบทั้งหมด

        // ---------------- Queue ----------------
        // FIFO (First In First Out), ใช้ LinkedList implement
        Queue<Integer> queue = new LinkedList<>();
        queue.offer(1); // เพิ่มท้าย → [1]
        queue.offer(2); // [1,2]
        queue.offer(3); // [1,2,3]

        System.out.println("Queue: " + queue);
        System.out.println("Queue poll: " + queue.poll()); // เอาหัวออก → 1
        System.out.println("Queue peek: " + queue.peek()); // ดูหัว → 2
        System.out.println("Queue isEmpty? " + queue.isEmpty()); // false

        queue.clear(); // ลบทั้งหมด
    }
}