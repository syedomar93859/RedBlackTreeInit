

class Node {
    int key;
    Node left;
    Node right;
    Node parent;
    boolean red;  // true = red, false = black

    // constructor
    Node(int key) {
        this.key = key;
        this.left = null;
        this.right = null;
        this.parent = null;
        this.red = false;  // default (you can adjust if needed)
    }
}
