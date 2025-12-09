class RedBlackTree {
    private RBNode root;
    private final RBNode NIL = new RBNode(-1); // Листя
    {
        NIL.isRed = false;
    }
    public RedBlackTree() {
        root = NIL;
    }
    public void insert(int value) {
        RBNode node = new RBNode(value);
        node.left = NIL;
        node.right = NIL;
        insertNode(node);
    }
    private void insertNode(RBNode node) {
        RBNode y = null;
        RBNode x = root;
        while (x != NIL) {
            y = x;
            if (node.value < x.value) {
                x = x.left;
            } else {
                x = x.right;
            }
        }
        node.parent = y;
        if (y == null) {
            root = node;
        } else if (node.value < y.value) {
            y.left = node;
        } else {
            y.right = node;
        }
        node.left = NIL;
        node.right = NIL;
        node.isRed = true;
        fixInsert(node);
    }
    private void fixInsert(RBNode k) {
        RBNode u;
        while (k.parent != null && k.parent.isRed) {
            if (k.parent == k.parent.parent.left) {
                u = k.parent.parent.right;
                if (u != null && u.isRed) {
                    k.parent.isRed = false;
                    u.isRed = false;
                    k.parent.parent.isRed = true;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.right) {
                        k = k.parent;
                        leftRotate(k);
                    }
                    k.parent.isRed = false;
                    k.parent.parent.isRed = true;
                    rightRotate(k.parent.parent);
                }
            } else {
                u = k.parent.parent.left;
                if (u != null && u.isRed) {
                    k.parent.isRed = false;
                    u.isRed = false;
                    k.parent.parent.isRed = true;
                    k = k.parent.parent;
                } else {
                    if (k == k.parent.left) {
                        k = k.parent;
                        rightRotate(k);
                    }
                    k.parent.isRed = false;
                    k.parent.parent.isRed = true;
                    leftRotate(k.parent.parent);
                }
            }
        }
        root.isRed = false;
    }
    private void leftRotate(RBNode x) {
        RBNode y = x.right;
        x.right = y.left;
        if (y.left != NIL) {
            y.left.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            this.root = y;
        } else if (x == x.parent.left) {
            x.parent.left = y;
        } else {
            x.parent.right = y;
        }
        y.left = x;
        x.parent = y;
    }
    private void rightRotate(RBNode x) {
        RBNode y = x.left;
        x.left = y.right;
        if (y.right != NIL) {
            y.right.parent = x;
        }
        y.parent = x.parent;
        if (x.parent == null) {
            this.root = y;
        } else if (x == x.parent.right) {
            x.parent.right = y;
        } else {
            x.parent.left = y;
        }
        y.right = x;
        x.parent = y;
    }
    public void inOrder() {
        inOrderHelper(this.root);
    }
    private void inOrderHelper(RBNode node) {
        if (node != NIL) {
            inOrderHelper(node.left);
            System.out.print(node + " ");
            inOrderHelper(node.right);
        }
    }
    public void display() {
        displayHelper(this.root, "", true);
    }
    private void displayHelper(RBNode node, String indent, boolean last) {
        if (node != NIL) {
            System.out.print(indent);
            if (last) {
                System.out.print("R----");
                indent += "     ";
            } else {
                System.out.print("L----");
                indent += "|    ";
            }
            System.out.println(node);
            displayHelper(node.left, indent, false);
            displayHelper(node.right, indent, true);
        }
    }
}
