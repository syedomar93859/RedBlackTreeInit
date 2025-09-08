// Name: Syed Omar
// UCID: 30206798
// Course: CPSC 331
// Lecture: LEC 02
// Tutorial: TUT 01



import java.io.StringWriter;

public class RedBlackTree implements Dictionary {

    private Node root; // This is root node of the tree

    private final Node NIL = new Node(Integer.MIN_VALUE); // This is a sentinel NIl node

    //constructor to initialize NIL to set up root
    public RedBlackTree() {
        root = NIL; // setting up root with NIL which means the tree is initially empty
    }

    // empty(): returns true iff the dictionary
    // is empty.
    public boolean empty(){
        return root == NIL; // Returns true is root is NIL and returns false when root is not NIL
    }

    // insert(k): inserts k and returns true if k is
    // not already in the dictionary; otherwise
    // returns false without inserting k.
    public boolean insert(int k) {
        Node x = root;  // Store the root node in x
        Node y = NIL;   // Store the nil node in y
        Node newNode = new Node(k);
        if (member(k)){
            return false;
        }
        while (x != NIL) {
            y = x;
            if (newNode.key < x.key) {
                x = x.left;
            } else {
                x = x.right;
            }
        }
        newNode.parent = y;

        //Set node as root
        if (y == NIL) {
            root = newNode;
            //Set node as left child of p
        } else if (y.key > newNode.key) {
            y.left = newNode;
            //Set node as right child of p
        } else {
            y.right = newNode;
        }
        newNode.left = NIL;
        newNode.right = NIL;
        newNode.red = true;
        insertFixup(newNode);
        return true;
    }

    private void insertFixup(Node newNode) {
        while (newNode.parent.red){
            if (newNode.parent == newNode.parent.parent.left) {
                Node uncle = newNode.parent.parent.right;
                //Case Color.RED: Node's uncle is red
                if (uncle.red) {
                    newNode.parent.red = false;
                    uncle.red = false;
                    newNode.parent.parent.red = true;
                    newNode = newNode.parent.parent;
                    //Node's uncle is black
                } else {
                    //Case 2: Node is a right child
                    if (newNode == newNode.parent.right) {
                        newNode = newNode.parent;
                        leftRotate(newNode);
                    }
                    //Case 3: node and its p are both right children
                    newNode.parent.red = false;
                    newNode.parent.parent.red = true;
                    rightRotate(newNode.parent.parent);
                }
                //Node's p is a right child
            } else {
                Node uncle = newNode.parent.parent.left;
                //Case Color.RED: Node's uncle is red
                if (uncle.red) {
                    newNode.parent.red = false;
                    uncle.red = false;
                    newNode.parent.parent.red = true;
                    newNode = newNode.parent.parent;
                    //Node's uncle is black
                } else {
                    //Case 2: Node is a right child
                    if (newNode == newNode.parent.left) {
                        newNode = newNode.parent;
                        rightRotate(newNode);
                    }
                    //Case 3: node and its p are both right children
                    newNode.parent.red = false;
                    newNode.parent.parent.red = true;
                    leftRotate(newNode.parent.parent);
                }
            }
        }
        root.red = false;
    }

    private void rightRotate(Node parent) {
        Node y = parent.left;
        parent.left = y.right;
        if (y.right != NIL) {
            y.right.parent = parent;
        }
        y.parent = parent.parent;
        if (parent.parent == NIL) {
            root = y;
        } else if (parent == parent.parent.right) {
            parent.parent.right = y;
        } else {
            parent.parent.left = y;
        }
        y.right = parent;
        parent.parent = y;
    }

    private void leftRotate(Node newNode) {
        Node y = newNode.right;
        newNode.right = y.left;
        if (y.left != NIL) {
            y.left.parent = newNode;
        }
        y.parent = newNode.parent;
        if (newNode.parent == NIL) {
            root = y;
        } else if (newNode == newNode.parent.left) {
            newNode.parent.left = y;
        } else {
            newNode.parent.right = y;
        }
        y.left = newNode;
        newNode.parent = y;
    }

    // delete(k): deletes k and returns true if k is
    // a member of the dictionary; otherwise returns
    // false without deleting k.
    public boolean delete(int k){
        if (empty()) throw new RuntimeException("Failed to delete key: The tree must be empty.");
        Node node = findNode(root, k);
        if (node == null) return false;
        Node x;
        Node y = node;
        boolean color = y.red;
        if (node.left == NIL) {
            x = node.right;
            transplant(node, node.right);
            if (!color) {
                deleteFixup(x);
            }
            return true;
        } else if (node.right == NIL) {
            x = node.left;
            transplant(node, node.left);
            if (!color) {
                deleteFixup(x);
            }
            return true;
        } else {
            y = minimum(node.right);
            color = y.red;
            x = y.right;
            if (y.parent == node) {
                x.parent = y;
            } else {
                transplant(y, y.right);
                y.right = node.right;
                y.right.parent = y;
            }
            transplant(node, y);
            y.left = node.left;
            y.left.parent = y;
            y.red = node.red;
            if (!color) {
                deleteFixup(x);
            }
            return true;
        }
    }

    private void deleteFixup(Node x) {
        while (x != root && !x.red) {
            if (x == x.parent.left) {
                Node sibling = x.parent.right;
                if (sibling.red) {
                    sibling.red = false;
                    x.parent.red = true;
                    leftRotate(x.parent);
                    sibling = x.parent.right;
                }
                if (!sibling.left.red && !sibling.right.red) {
                    sibling.red = true;
                    x = x.parent;
                } else {
                    if (!sibling.right.red) {
                        sibling.left.red = false;
                        sibling.red = true;
                        rightRotate(sibling);
                        sibling = x.parent.right;
                    }
                    sibling.red = x.parent.red;
                    x.parent.red = false;
                    sibling.right.red = false;
                    leftRotate(x.parent);
                    x = root;
                }
            } else {
                Node sibling = x.parent.left;
                if (sibling.red) {
                    sibling.red = false;
                    x.parent.red = true;
                    rightRotate(x.parent);
                    sibling = x.parent.left;
                }
                if (!sibling.left.red && !sibling.right.red) {
                    sibling.red = true;
                    x = x.parent;
                } else {
                    if (!sibling.left.red) {
                        sibling.right.red = false;
                        sibling.red = true;
                        leftRotate(sibling);
                        sibling = x.parent.left;
                    }
                    sibling.red = x.parent.red;
                    x.parent.red = false;
                    sibling.left.red = false;
                    rightRotate(x.parent);
                    x = root;
                }
            }
        }
        x.red = false;
    }

    private Node minimum(Node node) {
        while (node.left != NIL) {
            node = node.left;
        }
        return node;

    }



    private Node findNode(Node node, int key) {
        //Base case: reached bottom of tree, value not found
        if (node == NIL) return null;
        //The value we're looking for is less than the current value
        if (key < node.key) return findNode(node.left, key);
            //The value we're looking for is greater than the current value
        else if (key > node.key) return findNode(node.right, key);
            //We found the node we were looking for
        else return node;
    }

    private void transplant(Node node, Node y) {
        if (node.parent == NIL) {
            root = y;
        } else if (node == node.parent.left) {
            node.parent.left = y;
        } else {
            node.parent.right = y;
        }
        y.parent = node.parent;

    }

    // member(k): returns true iff k is a member.

    public boolean member(int k){
        return findNode(root, k) != null;
    }

    @Override
    public String toString() {
        return traversePreorder(root, "*", new StringBuilder());
    }

    private String traversePreorder(Node node, String address, StringBuilder sb) {
        String color;
        if (node == NIL) {
            return sb.toString();
        }
        if (node.red){
            color = "red";
        }else{
            color = "black";
        }
        sb.append(address + ":" + color + ":" + node.key + "\n");
            //print x.key
        traversePreorder(node.left, address + "L", sb);
        traversePreorder(node.right, address + "R", sb);
        return sb.toString();
    }

}