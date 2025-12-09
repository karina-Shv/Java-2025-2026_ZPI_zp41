class Node {
    int value;
    Color color;
    Node left, right, parent;

    Node(int value) {
        this.value = value;
        this.color = Color.RED; // новий вузол завжди червоний
    }

    @Override
    public String toString() {
        return value + "(" + (color == Color.RED ? "R" : "B") + ")";
    }
}