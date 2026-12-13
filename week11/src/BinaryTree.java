public class BinaryTree {
    class node {
        private Object data;
        private node left;
        private node right;

        node(Object data, node left, node right) {
            this.data = data;
            this.left = left;
            this.right = right;
        }

        boolean isLeaf() {
            return this.left == null && this.right == null;
        }
    }

    node root;

    BinaryTree() {
        root = null;
    }

    void insert(Object value) {
        if (root == null) {
            root = new node(value, null, null);
        } else {
            node temp = root;
            int iValue = Integer.parseInt(value.toString());
            while (true) {
                int iTemp = Integer.parseInt(temp.data.toString());
                if (iValue < iTemp) {
                    if (temp.left == null) {
                        temp.left = new node(value, null, null);
                        break;
                    } else {
                        temp = temp.left;
                    }
                } else {
                    if (temp.right == null) {
                        temp.right = new node(value, null, null);
                        break;
                    } else {
                        temp = temp.right;
                    }
                }
            }

        }
    }

    void printPreOrder(node leaf) {
        if (leaf == null) {
            return;
        }

        System.out.print(leaf.data + " ");
        printPreOrder(leaf.left);
        printPreOrder(leaf.right);
    }

    void printInOrder(node leaf) {
        if (leaf == null) {
            return;
        }
        printInOrder(leaf.left);
        System.out.print(leaf.data + " ");
        printInOrder(leaf.right);
    }

    void printPostOrder(node leaf) {
        if (leaf == null) {
            return;
        }
        printPostOrder(leaf.left);
        printPostOrder(leaf.right);
        System.out.print(leaf.data + " ");
    }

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

    void destroyTree(node leaf) {
        if (leaf == null) {
            return;
        }
        leaf.left = null;
        leaf.right = null;
        leaf.data = null;
        if (root == leaf) {
            root = null;
        }
    }
}
