public class test {
    public static void insertionSort(int[] data, int size) {
        int temp, i, j;

        // ทำซ้ำตั้งแต่ i = 1 จนถึง size - 1
        for (i = 1; i < size; i++) {
            temp = data[i]; // 3.1 กำหนด temp = data[i]
            j = i - 1; // 3.2 กำหนด j = i - 1
            // 3.3 ทำซ้ำขณะที่ j >= 0 และ data[j] > temp
            while (j >= 0 && data[j] > temp) {
                data[j + 1] = data[j]; // 3.3.1
                j = j - 1; // 3.3.2
            }
            // 4. กำหนด data[j + 1] = temp
            data[j + 1] = temp;
        }
    }

    public static void selectionSort(int[] data, int size) {
        int temp, min, i, j;
        // ทำซ้ำตั้งแต่ i = 0 จนถึง size - 2
        for (i = 0; i < size - 1; i++) {
            min = i; // 3.1 กำหนดให้ min = i
            // 3.2 ทำซ้ำตั้งแต่ j = i + 1 จนถึง size - 1
            for (j = i + 1; j < size; j++) {
                // 3.2.1 ถ้า data[j] < data[min]
                if (data[j] < data[min]) {
                    min = j; // 3.2.1.1 กำหนดให้ min = j
                }
            }
            // 3.3 - 3.5 สลับค่า
            temp = data[i];
            data[i] = data[min];
            data[min] = temp;
        }
    }

    public static void bubbleSort(int[] data, int size) {
        int temp, i, j;
        // ทำซ้ำตั้งแต่ i = 1 ถึง size - 1
        for (i = 1; i < size; i++) {
            // ทำซ้ำตั้งแต่ j = size - 1 จนลดลงเท่ากับ i
            for (j = size - 1; j >= i; j--) {
                // ถ้า data[j] < data[j - 1] ให้สลับค่า
                if (data[j] < data[j - 1]) {
                    // 3.1.1.1
                    temp = data[j];
                    // 3.1.1.2
                    data[j] = data[j - 1];
                    // 3.1.1.3
                    data[j - 1] = temp;
                }
            }
        }
    }

    public static void shellSort(int[] data, int size) {
        int gap, temp, i, j;
        // 3. ทำซ้ำตั้งแต่ gap = size / 2 จนกว่า gap > 0
        for (gap = size / 2; gap > 0; gap /= 2) {
            // 3.1 ทำซ้ำตั้งแต่ i = gap จนถึง size - 1
            for (i = gap; i < size; i++) {
                temp = data[i]; // 3.1.1
                j = i - gap; // 3.1.2
                // 3.1.3 ทำซ้ำจนกว่า j < 0 หรือ data[j] <= temp
                while (j >= 0 && data[j] > temp) {
                    data[j + gap] = data[j]; // 3.1.3.1
                    j = j - gap; // 3.1.3.2
                }
                data[j + gap] = temp; // 3.1.4
            }
        }
    }

    // ฟังก์ชันหลักของ Radix Sort
    public static void radixSort(int[] data, int size) {
        // 1. หาค่ามากที่สุดในอาเรย์ เพื่อดูจำนวนหลัก
        int max = getMax(data, size);
        // 2. ทำ Counting Sort ตามแต่ละหลัก (หน่วย, สิบ, ร้อย, ...)
        for (int exp = 1; max / exp > 0; exp *= 10) {
            countingSortByDigit(data, size, exp);
        }
    }

    // หาค่ามากที่สุดในอาเรย์
    public static int getMax(int[] data, int size) {
        int max = data[0];
        for (int i = 1; i < size; i++) {
            if (data[i] > max)
                max = data[i];
        }
        return max;
    }

    // Counting Sort ตามหลัก (exp = 1 หน่วย, 10 สิบ, 100 ร้อย)
    public static void countingSortByDigit(int[] data, int size, int exp) {
        int[] output = new int[size]; // อาเรย์ชั่วคราวเก็บผลลัพธ์
        int[] count = new int[10]; // นับจำนวนของแต่ละหลัก (0-9)
        // 1. นับจำนวนตัวเลขในแต่ละหลัก
        for (int i = 0; i < size; i++) {
            int digit = (data[i] / exp) % 10;
            count[digit]++;
        }
        // 2. ทำให้ count[i] เป็นตำแหน่งสุดท้ายของ digit i ใน output
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }
        // 3. สร้าง output โดยเรียงจากหลังไปหน้า (เพื่อให้ stable)
        for (int i = size - 1; i >= 0; i--) {
            int digit = (data[i] / exp) % 10;
            output[count[digit] - 1] = data[i];
            count[digit]--;
        }
        // 4. คัดลอกผลลัพธ์กลับไปยัง data[]
        for (int i = 0; i < size; i++) {
            data[i] = output[i];
        }
    }

    public static void mergeSort(int[] data, int left, int right) {
        if (left < right) {
            // 1. หาค่ากลาง
            int mid = (left + right) / 2;
            // 2. แบ่งด้านซ้าย
            mergeSort(data, left, mid);
            // 3. แบ่งด้านขวา
            mergeSort(data, mid + 1, right);
            // 4. รวม (Merge) ทั้งสองด้านเข้าด้วยกัน
            merge(data, left, mid, right);
        }
    }

    // ฟังก์ชันรวมอาเรย์ย่อยสองฝั่ง
    public static void merge(int[] data, int left, int mid, int right) {
        int n1 = mid - left + 1; // ขนาดของฝั่งซ้าย
        int n2 = right - mid; // ขนาดของฝั่งขวา
        int[] L = new int[n1];
        int[] R = new int[n2];
        // คัดลอกข้อมูลไปยังอาเรย์ย่อย
        for (int i = 0; i < n1; i++)
            L[i] = data[left + i];
        for (int j = 0; j < n2; j++)
            R[j] = data[mid + 1 + j];
        int i = 0, j = 0, k = left;
        // รวมข้อมูลกลับเข้าด้วยกันตามลำดับน้อยไปมาก
        while (i < n1 && j < n2) {
            if (L[i] <= R[j]) {
                data[k] = L[i];
                i++;
            } else {
                data[k] = R[j];
                j++;
            }
            k++;
        }
        // คัดลอกค่าที่เหลือใน L (ถ้ามี)
        while (i < n1) {
            data[k] = L[i];
            i++;
            k++;
        }
        // คัดลอกค่าที่เหลือใน R (ถ้ามี)
        while (j < n2) {
            data[k] = R[j];
            j++;
            k++;
        }
    }

    public static void quickSort(int[] arr, int left, int right) {
        int i = left, j = right;
        int tmp;
        int pivot = arr[(left + right) / 2]; // เลือก pivot ตรงกลาง
        // --- partition ---
        while (i <= j) {
            while (arr[i] < pivot)
                i++;
            while (arr[j] > pivot)
                j--;
            if (i <= j) {
                tmp = arr[i];
                arr[i] = arr[j];
                arr[j] = tmp;
                i++;
                j--;
            }
        }
        // --- recursion ---
        if (left < j)
            quickSort(arr, left, j);
        if (i < right)
            quickSort(arr, i, right);
    }

    public static int sequentialSearch(int[] data, int key) {
        for (int i = 0; i < data.length; i++) {
            if (data[i] == key) {
                return i; // เจอค่า key แล้ว คืนตำแหน่งกลับ
            }
        }
        return -1; // ไม่เจอเลย คืน -1
    }

    public static int binarySearch(int[] data, int size, int key) {
        int left = 0;
        int right = size - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (data[mid] == key) {
                return mid; // เจอค่าที่ค้นหา
            } else if (data[mid] < key) {
                left = mid + 1; // ไปฝั่งขวา
            } else {
                right = mid - 1; // ไปฝั่งซ้าย
            }
        }
        return -1; // ไม่เจอเลย
    }
    public class BinaryTree {
    class node {
        Object data;
        node left;
        node right;
        int height;

        node(Object data) {
            this.data = data;
            this.left = null;
            this.right = null;
            this.height = 1;
        }

        boolean isLeaf() {
            return left == null && right == null;
        }
    }

    node root;

    BinaryTree() {
        root = null;
    }

    // ✅ ตรวจว่าเป็น Full Binary Tree หรือไม่
    boolean isFullBinaryTree(node leaf) {
        if (leaf == null) return true;
        if (leaf.isLeaf()) return true;
        if (leaf.left == null || leaf.right == null) return false;
        return isFullBinaryTree(leaf.left) && isFullBinaryTree(leaf.right);
    }

    // ✅ คืนค่า height ของ node
    private int getHeight(node leaf) {
        if (leaf == null) return 0;
        return leaf.height;
    }

    // ✅ ตรวจว่าเป็น Balanced Binary Tree หรือไม่
    boolean isBalancedBinaryTree(node leaf) {
        if (leaf == null) return true;

        int leftHeight = getHeight(leaf.left);
        int rightHeight = getHeight(leaf.right);

        if (Math.abs(leftHeight - rightHeight) <= 1
                && isBalancedBinaryTree(leaf.left)
                && isBalancedBinaryTree(leaf.right)) {
            return true;
        }

        return false;
    }

    // ✅ Insert (AVL Balanced)
    void insert(Object value) {
        root = insertRec(root, value);
    }

    private node insertRec(node leaf, Object value) {
        if (leaf == null) {
            return new node(value);
        }

        int intValue = Integer.parseInt(value.toString());
        int intData = Integer.parseInt(leaf.data.toString());

        // BST insert
        if (intValue < intData)
            leaf.left = insertRec(leaf.left, value);
        else if (intValue > intData)
            leaf.right = insertRec(leaf.right, value);
        else
            return leaf; // ไม่แทรกซ้ำ

        // อัปเดตความสูง
        leaf.height = 1 + Math.max(getHeight(leaf.left), getHeight(leaf.right));

        // Balance factor
        int balance = getBalance(leaf);

        // 🌀 Left Heavy
        if (balance > 1 && intValue < Integer.parseInt(leaf.left.data.toString()))
            return rotateRight(leaf);

        // 🌀 Right Heavy
        if (balance < -1 && intValue > Integer.parseInt(leaf.right.data.toString()))
            return rotateLeft(leaf);

        // 🌀 Left Right
        if (balance > 1 && intValue > Integer.parseInt(leaf.left.data.toString())) {
            leaf.left = rotateLeft(leaf.left);
            return rotateRight(leaf);
        }

        // 🌀 Right Left
        if (balance < -1 && intValue < Integer.parseInt(leaf.right.data.toString())) {
            leaf.right = rotateRight(leaf.right);
            return rotateLeft(leaf);
        }

        return leaf;
    }

    // ✅ Delete
    void delete(Object value) {
        root = deleteRec(root, value);
    }

    private node deleteRec(node leaf, Object value) {
        if (leaf == null) return null;

        int intValue = Integer.parseInt(value.toString());
        int intData = Integer.parseInt(leaf.data.toString());

        if (intValue < intData) {
            leaf.left = deleteRec(leaf.left, value);
        } else if (intValue > intData) {
            leaf.right = deleteRec(leaf.right, value);
        } else {
            // ลบเจอ
            if (leaf.left == null || leaf.right == null) {
                node temp = (leaf.left != null) ? leaf.left : leaf.right;

                if (temp == null) {
                    leaf = null;
                } else {
                    leaf = temp;
                }
            } else {
                node successor = findMin(leaf.right);
                leaf.data = successor.data;
                leaf.right = deleteRec(leaf.right, successor.data);
            }
        }

        if (leaf == null) return null;

        // อัปเดตความสูง
        leaf.height = 1 + Math.max(getHeight(leaf.left), getHeight(leaf.right));

        // Balance factor
        int balance = getBalance(leaf);

        // 🌀 Balance cases
        if (balance > 1 && getBalance(leaf.left) >= 0)
            return rotateRight(leaf);

        if (balance > 1 && getBalance(leaf.left) < 0) {
            leaf.left = rotateLeft(leaf.left);
            return rotateRight(leaf);
        }

        if (balance < -1 && getBalance(leaf.right) <= 0)
            return rotateLeft(leaf);

        if (balance < -1 && getBalance(leaf.right) > 0) {
            leaf.right = rotateRight(leaf.right);
            return rotateLeft(leaf);
        }

        return leaf;
    }

    private node findMin(node leaf) {
        while (leaf.left != null)
            leaf = leaf.left;
        return leaf;
    }

    // ✅ Rotation helpers
    private int getBalance(node leaf) {
        if (leaf == null) return 0;
        return getHeight(leaf.left) - getHeight(leaf.right);
    }

    private node rotateRight(node y) {
        node x = y.left;
        node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));

        return x;
    }

    private node rotateLeft(node x) {
        node y = x.right;
        node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));

        return y;
    }

    // ✅ Traversals
    void printPreOrder(node leaf) {
        if (leaf == null) return;
        System.out.print(leaf.data + " ");
        printPreOrder(leaf.left);
        printPreOrder(leaf.right);
    }

    void printInOrder(node leaf) {
        if (leaf == null) return;
        printInOrder(leaf.left);
        System.out.print(leaf.data + " ");
        printInOrder(leaf.right);
    }

    void printPostOrder(node leaf) {
        if (leaf == null) return;
        printPostOrder(leaf.left);
        printPostOrder(leaf.right);
        System.out.print(leaf.data + " ");
    }

    // ✅ Search
    boolean search(Object value) {
        return searchRec(root, value);
    }

    private boolean searchRec(node leaf, Object value) {
        if (leaf == null) return false;

        int intValue = Integer.parseInt(value.toString());
        int intData = Integer.parseInt(leaf.data.toString());

        if (intValue == intData) return true;
        if (intValue < intData)
            return searchRec(leaf.left, value);
        else
            return searchRec(leaf.right, value);
    }

    // ✅ Destroy tree
    void destroyTree(node leaf) {
        if (leaf == null) return;
        destroyTree(leaf.left);
        destroyTree(leaf.right);
        leaf.left = null;
        leaf.right = null;
        if (leaf == root) root = null;
    }
}
}
