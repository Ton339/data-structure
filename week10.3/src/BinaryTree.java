public class BinaryTree {
    // ✅ คลาสย่อยเก็บโครงสร้างของ node ในต้นไม้
    class node {
        Object data; // ค่าข้อมูลใน node
        node left; // ลูกซ้าย
        node right; // ลูกขวา
        int height; // ความสูงของ node (ใช้ใน AVL)
        node(Object data) {
            this.data = data;
            this.left = null;
            this.right = null;
            this.height = 1; // node ใหม่จะมีความสูงเริ่มต้น = 1
        }
        // ตรวจว่าเป็นใบหรือไม่ (ไม่มีลูกซ้ายและขวา)
        boolean isLeaf() {
            return left == null && right == null;
        }
    }
    node root; // โหนดรากของต้นไม้
    BinaryTree() {
        root = null; // เริ่มต้นต้นไม้เปล่า
    }
    // ✅ ตรวจว่าเป็น Full Binary Tree หรือไม่
    // Full = ทุก node ต้องมี 0 หรือ 2 ลูกเท่านั้น
    boolean isFullBinaryTree(node leaf) {
        if (leaf == null)
            return true; // ต้นไม้เปล่าถือว่าเป็น Full
        if (leaf.isLeaf())
            return true; // ถ้าเป็นใบก็ถือว่า Full
        if (leaf.left == null || leaf.right == null)
            return false; // ถ้ามีลูกข้างเดียวไม่ใช่ Full
        return isFullBinaryTree(leaf.left) && isFullBinaryTree(leaf.right);
    }
    // ✅ คืนค่า height ของ node
    private int getHeight(node leaf) {
        if (leaf == null)
            return 0;
        return leaf.height;
    }
    // ✅ ตรวจว่าเป็น Balanced Binary Tree หรือไม่
    // Balanced = ความสูงซ้าย-ขวาต่างกันไม่เกิน 1 ทุก node
    boolean isBalancedBinaryTree(node leaf) {
        if (leaf == null)
            return true;
        int leftHeight = getHeight(leaf.left);
        int rightHeight = getHeight(leaf.right);
        // ตรวจ balance ที่ node ปัจจุบันและลูก
        return Math.abs(leftHeight - rightHeight) <= 1
                && isBalancedBinaryTree(leaf.left)
                && isBalancedBinaryTree(leaf.right);
    }
    // ✅ Insert แบบ AVL (เพิ่มข้อมูลพร้อมปรับ balance อัตโนมัติ)
    void insert(Object value) {
        root = insertRec(root, value);
    }
    private node insertRec(node leaf, Object value) {
        // ถ้ายังไม่มี node -> สร้างใหม่
        if (leaf == null) {
            return new node(value);
        }
        int intValue = Integer.parseInt(value.toString());
        int intData = Integer.parseInt(leaf.data.toString());
        // BST ปกติ: ซ้าย < root < ขวา
        if (intValue < intData)
            leaf.left = insertRec(leaf.left, value);
        else if (intValue > intData)
            leaf.right = insertRec(leaf.right, value);
        else
            return leaf; // ห้ามซ้ำ
        // อัปเดตความสูงของ node
        leaf.height = 1 + Math.max(getHeight(leaf.left), getHeight(leaf.right));
        // คำนวณ Balance Factor
        int balance = getBalance(leaf);
        // 🌀 จัดการ 4 กรณีของ AVL rotation
        // 1. Left-Left
        if (balance > 1 && intValue < Integer.parseInt(leaf.left.data.toString()))
            return rotateRight(leaf);
        // 2. Right-Right
        if (balance < -1 && intValue > Integer.parseInt(leaf.right.data.toString()))
            return rotateLeft(leaf);
        // 3. Left-Right
        if (balance > 1 && intValue > Integer.parseInt(leaf.left.data.toString())) {
            leaf.left = rotateLeft(leaf.left);
            return rotateRight(leaf);
        }
        // 4. Right-Left
        if (balance < -1 && intValue < Integer.parseInt(leaf.right.data.toString())) {
            leaf.right = rotateRight(leaf.right);
            return rotateLeft(leaf);
        }
        return leaf;
    }
    // ✅ ลบข้อมูลจากต้นไม้ (AVL Delete)
    void delete(Object value) {
        root = deleteRec(root, value);
    }
    private node deleteRec(node leaf, Object value) {
        if (leaf == null)
            return null;
        int intValue = Integer.parseInt(value.toString());
        int intData = Integer.parseInt(leaf.data.toString());
        // หา node ที่ต้องลบ
        if (intValue < intData) {
            leaf.left = deleteRec(leaf.left, value);
        } else if (intValue > intData) {
            leaf.right = deleteRec(leaf.right, value);
        } else {
            // ✅ พบ node ที่ต้องลบ
            if (leaf.left == null || leaf.right == null) {
                node temp = (leaf.left != null) ? leaf.left : leaf.right;

                // ไม่มีลูกเลย → ลบตรง ๆ
                if (temp == null) {
                    leaf = null;
                } else {
                    leaf = temp; // มีลูกข้างเดียว → ชดเชยด้วยลูกนั้น
                }
            } else {
                // มีลูก 2 ข้าง → หา successor (ค่าที่เล็กสุดฝั่งขวา)
                node successor = findMin(leaf.right);
                leaf.data = successor.data;
                leaf.right = deleteRec(leaf.right, successor.data);
            }
        }
        if (leaf == null)
            return null;
        // อัปเดตความสูง
        leaf.height = 1 + Math.max(getHeight(leaf.left), getHeight(leaf.right));
        // ✅ ปรับสมดุล AVL
        int balance = getBalance(leaf);
        // 4 กรณีหมุน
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
    // ✅ คืน node ที่มีค่าน้อยที่สุดใน subtree
    private node findMin(node leaf) {
        while (leaf.left != null)
            leaf = leaf.left;
        return leaf;
    }
    // ✅ คำนวณ Balance Factor
    private int getBalance(node leaf) {
        if (leaf == null)
            return 0;
        return getHeight(leaf.left) - getHeight(leaf.right);
    }
    // ✅ หมุนขวา (Right Rotation)
    private node rotateRight(node y) {
        node x = y.left;
        node T2 = x.right;
        // หมุน
        x.right = y;
        y.left = T2;
        // อัปเดตความสูงใหม่
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        return x; // x คือ root ใหม่หลังหมุน
    }
    // ✅ หมุนซ้าย (Left Rotation)
    private node rotateLeft(node x) {
        node y = x.right;
        node T2 = y.left;
        // หมุน
        y.left = x;
        x.right = T2;
        // อัปเดตความสูงใหม่
        x.height = 1 + Math.max(getHeight(x.left), getHeight(x.right));
        y.height = 1 + Math.max(getHeight(y.left), getHeight(y.right));
        return y; // y คือ root ใหม่หลังหมุน
    }
    // ✅ Traversal ทั้ง 3 แบบ
    void printPreOrder(node leaf) {
        if (leaf == null)
            return;
        System.out.print(leaf.data + " ");
        printPreOrder(leaf.left);
        printPreOrder(leaf.right);
    }
    void printInOrder(node leaf) {
        if (leaf == null)
            return;
        printInOrder(leaf.left);
        System.out.print(leaf.data + " ");
        printInOrder(leaf.right);
    }
    void printPostOrder(node leaf) {
        if (leaf == null)
            return;
        printPostOrder(leaf.left);
        printPostOrder(leaf.right);
        System.out.print(leaf.data + " ");
    }
    // ✅ ค้นหาค่าภายในต้นไม้
    boolean search(Object value) {
        return searchRec(root, value);
    }
    private boolean searchRec(node leaf, Object value) {
        if (leaf == null)
            return false;
        int intValue = Integer.parseInt(value.toString());
        int intData = Integer.parseInt(leaf.data.toString());
        if (intValue == intData)
            return true;
        if (intValue < intData)
            return searchRec(leaf.left, value);
        else
            return searchRec(leaf.right, value);
    }
    // ✅ ทำลายต้นไม้ (ล้างหน่วยความจำ)
    void destroyTree(node leaf) {
        if (leaf == null)
            return;
        destroyTree(leaf.left);
        destroyTree(leaf.right);
        leaf.left = null;
        leaf.right = null;
        if (leaf == root)
            root = null;
    }
}
