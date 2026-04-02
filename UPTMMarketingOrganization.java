import java.util.Collections;
import java.util.PriorityQueue;

public class UPTMMarketingOptimization{

    //Min-Heap
    static class MinHeap {

    private PriorityQueue<Integer> heap = new PriorityQueue<>();

    public void insert(int value) {
        heap.add(value);
    }

    public int extractMin() {
        return heap.poll();
    }

    public String toString() {
        return heap.toString();
    }
}
 

    //Max-Heap
    static class MaxHeap {

        private PriorityQueue<Integer> heap =
            new PriorityQueue<>(Collections.reverseOrder());

        public void insert(int value) {
            heap.add(value);
        }

        public int extractMax() {
            return heap.poll();
        }

        public String toString() {
            return heap.toString();
        }
}

    //Splay Tree
    static class SplayTree {

    class Node {
        int key;
        Node left, right;

        Node(int key) {
            this.key = key;
        }
    }
    
    private Node root;

    //Right rotation
    private Node rightRotate(Node x) {
        Node y = x.left;
        x.left = y.right;
        y.right = x;
        return y;
    }

    //Left rotation
    private Node leftRotate(Node x) {
        Node y = x.right;
        x.right = y.left;
        y.left = x;
        return y;
    }

    // Splay function
    private Node splay(Node root, int key) {
        if (root == null || root.key == key)
            return root;

        // Key lies in left subtree
        if (key < root.key) {
            if (root.left == null) return root;

            // Zig-Zig
            if (key < root.left.key) {
                root.left.left = splay(root.left.left, key);
                root = rightRotate(root);
            }
            // Zig-Zag
            else if (key > root.left.key) {
                root.left.right = splay(root.left.right, key);
                if (root.left.right != null)
                    root.left = leftRotate(root.left);
            }

            return (root.left == null) ? root : rightRotate(root);
        }

        // Key lies in right subtree
        else {
            if (root.right == null) return root;

            // Zag-Zag
            if (key > root.right.key) {
                root.right.right = splay(root.right.right, key);
                root = leftRotate(root);
            }
            // Zag-Zig
            else if (key < root.right.key) {
                root.right.left = splay(root.right.left, key);
                if (root.right.left != null)
                    root.right = rightRotate(root.right);
            }

            return (root.right == null) ? root : leftRotate(root);
        }
    }

    //Insert
    public void insert(int key) {
        if (root == null) {
            root = new Node(key);
            return;
        }

        root = splay(root, key);

        if (root.key == key) return;

        Node newNode = new Node(key);

        if (key < root.key) {
            newNode.right = root;
            newNode.left = root.left;
            root.left = null;
        } else {
            newNode.left = root;
            newNode.right = root.right;
            root.right = null;
        }

        root = newNode;
    }

    //Search
    public boolean search(int key) {
        root = splay(root, key);
        return root != null && root.key == key;
    }

    //Get root
    public int getRoot() {
        return root != null ? root.key : -1;
    }
}
    //DIVIDE AND CONQUER
    static int[][] costMatrix = {  
        {0, 15, 25, 35},
        {15, 0, 30, 28},
        {25, 30, 0, 20},
        {35, 28, 20, 0}
    };

    static String[] locations = {"UPTM", "City B", "City C", "City D"};

    static String bestPath = "";
    static int minCostGlobal = Integer.MAX_VALUE;


 public static String divideAndConquerMCOP(int[][] dist) //main Divide and Conquer part
 {
    int n = dist.length;

    boolean[] visited = new boolean[n];
    visited[0] = true;

    bestPath = "";
    minCostGlobal = Integer.MAX_VALUE;

    divideAndConquerHelper(0, visited, 0, dist, n, "UPTM");

    return "Divide & Conquer Route: " + bestPath +
           " | Total Cost: " + minCostGlobal;

 }//end of a static method


 private static int divideAndConquerHelper(int pos, boolean[] visited,int currentCost, int[][] dist, int n, String path) //divide and conquer helper
{
   if(allVisited(visited))
    {
        int totalCost = currentCost + dist[pos][0];

        if(totalCost < minCostGlobal)
        {
            minCostGlobal = totalCost;
            bestPath = path + " -> UPTM";
        }

        return totalCost;
    }

    int minCost = Integer.MAX_VALUE;

    for(int i = 0; i < n; i++)
    {
        if(!visited[i])
        {
            visited[i] = true;

            int cost = divideAndConquerHelper(
                i,
                visited,
                currentCost + dist[pos][i],
                dist,
                n,
                path + " -> " + locations[i]
            );

            minCost = Math.min(minCost, cost);

            visited[i] = false;
        }
    }

    return minCost;
 }//end of a static method

 private static boolean allVisited(boolean[] visited) //check if all visited 
 {
      for(boolean v : visited)
    {
        if(!v) return false;
    }
    return true;
    
}

public static void main(String[] args)
{
    //--- Divide & Conquer
    System.out.println("\n--- MCOP RESULTS ---"); 
    System.out.println(divideAndConquerMCOP(costMatrix)); //for divide and conquer only


    //--- Splay Tree Demo (performance)
    System.out.println("\n--- SPLAY TREE ---");
    SplayTree tree = new SplayTree();

    tree.insert(20);
    tree.insert(10);
    tree.insert(30);

    //First search
    System.out.println("First search (10): " + tree.search(10));
    System.out.println("Root after first search: " + tree.getRoot());

    //Second search
    System.out.println("Second search (10): " + tree.search(10));
    System.out.println("Root after second search: " + tree.getRoot());


    //--- Min-Heap Demo   
    System.out.println("\n--- MIN HEAP ---");

    MinHeap heap = new MinHeap();

    heap.insert(10);
    heap.insert(3);
    heap.insert(15);
    heap.insert(5);

    System.out.println("Min Heap: " + heap);

    System.out.println("Removed: " + heap.extractMin());

    System.out.println("After removal: " + heap);


    //--- Max-Heap Demo
    System.out.println("\n--- MAX HEAP ---");

    MaxHeap maxHeap = new MaxHeap();

    maxHeap.insert(10);
    maxHeap.insert(3);
    maxHeap.insert(15);

    System.out.println("Max Heap: " + maxHeap);
    System.out.println("Removed: " + maxHeap.extractMax());
    System.out.println("After removal: " + maxHeap);
}

}//end of a static method
