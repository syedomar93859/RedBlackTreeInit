

public class Main {
    public static void main(String[] args) {

        // Create a Red-Black Tree
        RedBlackTree tree = new RedBlackTree();

        // Insert values
        System.out.println("Inserting values:");
        tree.insert(10);
        tree.insert(20);
        tree.insert(15);
        tree.insert(5);
        tree.insert(1);

        // Print the tree structure
        System.out.println("\nTree after insertions:");
        System.out.println(tree);

        // Check membership
        System.out.println("Is 15 in the tree? " + tree.member(15));
        System.out.println("Is 99 in the tree? " + tree.member(99));

        // Delete a value
        System.out.println("\nDeleting 15...");
        tree.delete(15);

        // Print again
        System.out.println("\nTree after deletion:");
        System.out.println(tree);
    }
}
