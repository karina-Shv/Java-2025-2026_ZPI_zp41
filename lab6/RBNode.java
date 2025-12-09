class RBNode {
    int value;
    RBNode left, right, parent;
    boolean isRed;

    RBNode(int value) {
        this.value = value;
        this.isRed = true; // новий вузол завжди червоний
    }

    @Override
    public String toString() {
        return value + (isRed ? "(R)" : "(B)");
    }
}
