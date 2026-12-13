class BinaryTree {
    class node {
        Object data;
        node left;
        node right;

        node(Object data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }

        boolean isLeaf() {
            return this.left == null && this.right == null;
        }
    }

    node root;

    BinaryTree() {
        root = null;
    }

    // ✅ INSERT (BST)
    void insert(Object value) {
        node newNode = new node(value);
        if (root == null) {
            root = newNode;
            return;
        }

        node current = root;
        node parent;
        int iValue = Integer.parseInt(value.toString());

        while (true) {
            parent = current;
            int iCurrent = Integer.parseInt(current.data.toString());
            if (iValue < iCurrent) {
                current = current.left;
                if (current == null) {
                    parent.left = newNode;
                    return;
                }
            } else {
                current = current.right;
                if (current == null) {
                    parent.right = newNode;
                    return;
                }
            }
        }
    }

    // ✅ DELETE (BST)
    void delete(Object value) {
        root = deleteRec(root, Integer.parseInt(value.toString()));
    }

    private node deleteRec(node root, int key) {
        if (root == null)
            return root;
        int data = Integer.parseInt(root.data.toString());

        if (key < data)
            root.left = deleteRec(root.left, key);
        else if (key > data)
            root.right = deleteRec(root.right, key);
        else {
            // เจอ node ที่จะลบ
            if (root.left == null)
                return root.right;
            else if (root.right == null)
                return root.left;

            root.data = minValue(root.right);
            root.right = deleteRec(root.right, Integer.parseInt(root.data.toString()));
        }
        return root;
    }

    private Object minValue(node root) {
        Object min = root.data;
        while (root.left != null) {
            min = root.left.data;
            root = root.left;
        }
        return min;
    }

    // ✅ TRAVERSALS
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

    // ✅ SEARCH
    boolean search(Object value) {
        node temp = root;
        int iValue = Integer.parseInt(value.toString());
        while (temp != null) {
            int iTemp = Integer.parseInt(temp.data.toString());
            if (iValue == iTemp) {
                return true;
            } else if (iValue < iTemp) {
                temp = temp.left;
            } else {
                temp = temp.right;
            }
        }
        return false;
    }

    // ✅ DESTROY TREE
    void destroyTree(node leaf) {
        if (this.root == leaf) {
            this.root = null;
        }
    }

    // ✅ FULL BINARY TREE
    boolean isFullBinaryTree(node leaf) {
        if (leaf == null)
            return true;
        if (leaf.left == null && leaf.right == null)
            return true;
        if (leaf.left != null && leaf.right != null)
            return isFullBinaryTree(leaf.left) && isFullBinaryTree(leaf.right);
        return false;
    }

    // ✅ BALANCED BINARY TREE
    boolean isBalancedBinaryTree(node leaf) {
        return checkHeight(leaf) != -1;
    }

    private int checkHeight(node leaf) {
        if (leaf == null)
            return 0;
        int left = checkHeight(leaf.left);
        if (left == -1)
            return -1;
        int right = checkHeight(leaf.right);
        if (right == -1)
            return -1;
        if (Math.abs(left - right) > 1)
            return -1;
        return Math.max(left, right) + 1;
    }
}