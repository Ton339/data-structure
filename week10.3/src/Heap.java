import java.util.Arrays;

class Heap {
    private int size; // จำนวนสมาชิกใน heap ปัจจุบัน
    private int[] data; // อาร์เรย์เก็บข้อมูลของ heap
    private boolean mode_max; // โหมด heap: true = Max Heap, false = Min Heap
    // ----------------- CONSTRUCTORS -----------------
    Heap() {
        size = 0;
        data = new int[0]; // เริ่มต้นอาร์เรย์ว่าง
        mode_max = true; // ค่าเริ่มต้นเป็น Max Heap
    }
    Heap(boolean mode) {
        size = 0;
        data = new int[0];
        mode_max = mode; // กำหนดโหมดจากพารามิเตอร์
    }
    // เปลี่ยนโหมด heap ระหว่าง max/min
    void setModeMax(boolean mode) {
        mode_max = mode;
    }
    // ----------------- HEAPIFY DOWN -----------------
    // ใช้หลังจากการลบข้อมูล เพื่อดันค่าจากบนลงล่างให้กลับมาเป็น heap ที่ถูกต้อง
    private void heapifyDown(int i) {
        int left = 2 * i + 1; // index ของลูกซ้าย
        int right = 2 * i + 2; // index ของลูกขวา
        int target = i; // ตำแหน่งที่อาจต้องสลับ
        if (mode_max) { // ถ้าเป็น Max Heap
            if (left < size && data[left] > data[target])
                target = left; // ถ้าลูกซ้ายมีค่ามากกว่า → เปลี่ยนเป้าหมาย
            if (right < size && data[right] > data[target])
                target = right; // ถ้าลูกขวามีค่ามากกว่า → เปลี่ยนเป้าหมายอีกที
        } else { // ถ้าเป็น Min Heap
            if (left < size && data[left] < data[target])
                target = left; // ถ้าลูกซ้ายมีค่าน้อยกว่า → เปลี่ยนเป้าหมาย
            if (right < size && data[right] < data[target])
                target = right; // ถ้าลูกขวามีค่าน้อยกว่า → เปลี่ยนเป้าหมายอีกที
        }
        // ถ้ามีการเปลี่ยนตำแหน่งเป้าหมาย → สลับค่าและทำ heapify ต่อ
        if (target != i) {
            int temp = data[i];
            data[i] = data[target];
            data[target] = temp;
            heapifyDown(target); // ทำซ้ำกับตำแหน่งที่ถูกสลับลงไป
        }
    }
    // ----------------- HEAPIFY UP -----------------
    // ใช้หลังจากการแทรกข้อมูล เพื่อดันค่าจากล่างขึ้นบนให้เป็น heap ที่ถูกต้อง
    private void heapifyUp(int i) {
        int parent = (i - 1) / 2; // index ของพ่อ
        if (i > 0) { // ถ้าไม่ใช่ root
            if ((mode_max && data[i] > data[parent]) || // ถ้าเป็น max heap และลูกใหญ่กว่าพ่อ
                    (!mode_max && data[i] < data[parent])) { // ถ้าเป็น min heap และลูกเล็กกว่าพ่อ
                // สลับค่า
                int temp = data[i];
                data[i] = data[parent];
                data[parent] = temp;
                heapifyUp(parent); // ทำซ้ำกับตำแหน่งพ่อ
            }
        }
    }
    // ----------------- INSERT -----------------
    // เพิ่มข้อมูลใหม่เข้าใน heap
    void insert(int value) {
        if (data == null)
            data = new int[0]; // กัน null
        data = Arrays.copyOf(data, size + 1); // ขยายอาร์เรย์ 1 ช่อง
        data[size] = value; // ใส่ค่าใหม่ที่ท้ายสุด
        size++; // เพิ่มขนาด heap
        heapifyUp(size - 1); // ดันค่าขึ้นให้ถูกต้องตามกฎ heap
    }
    // ----------------- DELETE -----------------
    // ลบค่าที่ต้องการออกจาก heap
    void delete(int value) {
        if (size == 0)
            return; // ถ้า heap ว่าง → ไม่ทำอะไร
        // ค้นหาตำแหน่งของค่าที่ต้องการลบ
        int index = -1;
        for (int i = 0; i < size; i++) {
            if (data[i] == value) {
                index = i;
                break;
            }
        }
        // ถ้าไม่เจอค่าที่ต้องการลบ → ออกจากฟังก์ชัน
        if (index == -1)
            return;
        // สลับกับค่าท้ายสุด
        data[index] = data[size - 1];
        size--; // ลดขนาด heap
        data = Arrays.copyOf(data, size); // ตัดขนาดอาร์เรย์
        // ดันค่าที่ถูกสลับให้กลับไปอยู่ในตำแหน่งที่ถูกต้อง
        heapifyDown(index);
    }
    // ----------------- PRINT ARRAY -----------------
    // แสดงค่าใน heap ทั้งหมดในรูปแบบ array
    void show_array() {
        System.out.print("[");
        for (int i = 0; i < size; i++) {
            System.out.print(data[i]);
            if (i + 1 < size)
                System.out.print(" ");
        }
        System.out.println("]");
    }
    // ----------------- TREE PRINT -----------------
    // คำนวณความสูงของ heap (ใช้เพื่อพิมพ์ tree)
    private int calculateHeapHeight(int n) {
        return (int) Math.floor(Math.log(n + 1) / Math.log(2));
    }
    // แสดง heap ในรูปแบบ tree (ระดับต่อระดับ)
    void show_tree() {
        if (size == 0) {
            System.out.println("(empty)");
            return;
        }
        int h = calculateHeapHeight(size); // คำนวณความสูงของต้นไม้
        int index = 0; // ตำแหน่งเริ่มต้นในอาร์เรย์
        // พิมพ์ข้อมูลทีละระดับ
        for (int level = 0; level <= h; level++) {
            int nodesAtLevel = (int) Math.pow(2, level); // จำนวน node ในแต่ละระดับ
            for (int i = 0; i < nodesAtLevel && index < size; i++) {
                System.out.print(data[index++] + " ");
            }
            System.out.println(); // ขึ้นบรรทัดใหม่แต่ละระดับ
        }
    }
}
