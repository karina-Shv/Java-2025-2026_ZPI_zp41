import java.util.*;

enum Color { RED, BLACK }
class RedBlackTree {
    private Node root;

    public void add(int value) {
        Node newNode = new Node(value);
        insertNode(newNode);
        fixInsert(newNode);
    }

    // Просте бінарне вставлення
    private void insertNode(Node node) {
        Node current = root;
        Node parent = null;

        while (current != null) {
            parent = current;
            if (node.value < current.value)
                current = current.left;
            else
                current = current.right;
        }

        node.parent = parent;
        if (parent == null)
            root = node;
        else if (node.value < parent.value)
            parent.left = node;
        else
            parent.right = node;
    }

    // Виправлення властивостей червоно-чорного дерева після вставлення
    private void fixInsert(Node node) {
        Node parent, grandParent;

        while ((parent = node.parent) != null && parent.color == Color.RED) {
            grandParent = parent.parent;
            if (grandParent == null) break;

            if (parent == grandParent.left) {
                Node uncle = grandParent.right;
                if (uncle != null && uncle.color == Color.RED) {
                    parent.color = Color.BLACK;
                    uncle.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    node = grandParent;
                } else {
                    if (node == parent.right) {
                        node = parent;
                        rotateLeft(node);
                        parent = node.parent;
                        grandParent = parent.parent;
                    }
                    parent.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    rotateRight(grandParent);
                }
            } else {
                Node uncle = grandParent.left;
                if (uncle != null && uncle.color == Color.RED) {
                    parent.color = Color.BLACK;
                    uncle.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    node = grandParent;
                } else {
                    if (node == parent.left) {
                        node = parent;
                        rotateRight(node);
                        parent = node.parent;
                        grandParent = parent.parent;
                    }
                    parent.color = Color.BLACK;
                    grandParent.color = Color.RED;
                    rotateLeft(grandParent);
                }
            }
        }
        root.color = Color.BLACK;
    }

    private void rotateLeft(Node node) {
        Node r = node.right;
        node.right = r.left;
        if (r.left != null) r.left.parent = node;
        r.parent = node.parent;
        if (node.parent == null) root = r;
        else if (node == node.parent.left) node.parent.left = r;
        else node.parent.right = r;
        r.left = node;
        node.parent = r;
    }

    private void rotateRight(Node node) {
        Node l = node.left;
        node.left = l.right;
        if (l.right != null) l.right.parent = node;
        l.parent = node.parent;
        if (node.parent == null) root = l;
        else if (node == node.parent.left) node.parent.left = l;
        else node.parent.right = l;
        l.right = node;
        node.parent = l;
    }

    // Симетричне відображення дерева
    public void printTree() {
        printTree(root);
    }

    private void printTree(Node root) {
        int maxLevel = maxLevel(root);
        printNodeInternal(Collections.singletonList(root), 1, maxLevel);
    }

    private void printNodeInternal(List<Node> nodes, int level, int maxLevel) {
        if (nodes.isEmpty() || nodes.stream().allMatch(n -> n == null)) return;

        int floor = maxLevel - level;
        int edgeLines = (int) Math.pow(2, Math.max(floor - 1, 0));
        int firstSpaces = (int) Math.pow(2, floor) - 1;
        int betweenSpaces = (int) Math.pow(2, floor + 1) - 1;

        printWhitespaces(firstSpaces);

        List<Node> newNodes = new ArrayList<>();
        for (Node node : nodes) {
            if (node != null) {
                System.out.print(node);
                newNodes.add(node.left);
                newNodes.add(node.right);
            } else {
                System.out.print(" ");
                newNodes.add(null);
                newNodes.add(null);
            }
            printWhitespaces(betweenSpaces);
        }
        System.out.println();

        for (int i = 1; i <= edgeLines; i++) {
            for (int j = 0; j < nodes.size(); j++) {
                printWhitespaces(firstSpaces - i);
                Node node = nodes.get(j);
                if (node == null) {
                    printWhitespaces(edgeLines + edgeLines + i + 1);
                    continue;
                }
                if (node.left != null) System.out.print("/");
                else printWhitespaces(1);

                printWhitespaces(i + i - 1);

                if (node.right != null) System.out.print("\\");
                else printWhitespaces(1);

                printWhitespaces(edgeLines + edgeLines - i);
            }
            System.out.println();
        }

        printNodeInternal(newNodes, level + 1, maxLevel);
    }

    private void printWhitespaces(int count) {
        for (int i = 0; i < count; i++) System.out.print(" ");
    }

    private int maxLevel(Node node) {
        if (node == null) return 0;
        return Math.max(maxLevel(node.left), maxLevel(node.right)) + 1;
    }
}


