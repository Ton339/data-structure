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
        if (leaf == null)
            return true;
        if (leaf.isLeaf())
            return true;
        if (leaf.left == null || leaf.right == null)
            return false;
        return isFullBinaryTree(leaf.left) && isFullBinaryTree(leaf.right);
    }

    // ✅ คืนค่า height ของ node
    private int getHeight(node leaf) {
        if (leaf == null)
            return 0;
        return leaf.height;
    }

    // ✅ ตรวจว่าเป็น Balanced Binary Tree หรือไม่
    boolean isBalancedBinaryTree(node leaf) {
        if (leaf == null)
            return true;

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
        if (leaf == null)
            return null;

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

        if (leaf == null)
            return null;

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
        if (leaf == null)
            return 0;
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

    // ✅ Search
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

    // ✅ Destroy tree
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
