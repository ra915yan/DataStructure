import java.util.Random;
import java.util.Random;

public class main {

    public static void main(String[] args) {

        

        Random rand = new Random();
        int[] numbers = new int[20];
        
        // Generate 20 random numbers between 0 and 99
        System.out.println("Generating 20 random numbers...");
        for (int i = 0; i < 20; i++) {
            numbers[i] = rand.nextInt(100);
        }

        // ---------------------------------------------------------
        // Demo 1: Binary Search Tree (BST)
        // ---------------------------------------------------------
        System.out.println("\n--- BST Demo ---");
        BST<Integer> bst = new BST<>();
        
        System.out.print("Inserting: ");
        for (int n : numbers) {
            System.out.print(n + " ");
            bst.insert(n, n); // Using 'n' as both key and data
        }
        System.out.println();
        
        // Note: You might need to add a simple traversal method to your BST class 
        // to see the output, as the slides didn't provide a public 'print' method.
        System.out.println("BST constructed. (In-order traversal would show sorted numbers)");


        // ---------------------------------------------------------
        // Demo 2: Binary Tree (BT)
        // ---------------------------------------------------------
        System.out.println("\n--- BT Demo ---");
        BT<Integer> bt = new BT<>();
        
        // Insert Root
        if (numbers.length > 0) {
            bt.insert(Relative.Root, numbers[0]);
        }

        // Randomly insert the rest
        // Since BT insert depends on 'current', we use a random walk strategy
        for (int i = 1; i < 20; i++) {
            boolean inserted = false;
            bt.find(Relative.Root); // Always start looking from root
            
            while (!inserted) {
                // Try to insert Left
                if (bt.insert(Relative.LeftChild, numbers[i])) {
                    inserted = true;
                } 
                // Try to insert Right
                else if (bt.insert(Relative.RightChild, numbers[i])) {
                    inserted = true;
                } 
                // If both full, randomly move down to a child and try again
                else {
                    if (rand.nextBoolean()) {
                        bt.find(Relative.LeftChild);
                    } else {
                        bt.find(Relative.RightChild);
                    }
                }
            }
        }
        System.out.println("BT constructed with 20 nodes randomly attached.");



        printInOrderBT(bt);
    }


    public static <T>void printInOrderBT(BT<T> tree){
        if(tree.empty())
            return;

        tree.find(Relative.Root);
        recPrintInOrderBT(tree);
    }

    public static <T>void recPrintInOrderBT(BT<T> tree){

        if(tree.find(Relative.LeftChild)){
            recPrintInOrderBT(tree);
            tree.find(Relative.Parent);
        }

        System.out.println(tree.retrieve());

        if(tree.find(Relative.RightChild)){
            recPrintInOrderBT(tree);
            tree.find(Relative.Parent);
        }
    }


}
        

