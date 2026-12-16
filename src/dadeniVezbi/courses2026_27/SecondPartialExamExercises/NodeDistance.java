package dadeniVezbi.courses2026_27.SecondPartialExamExercises;
/*You are given a complete tree where each edge has a weight of 2. For each pair of nodes you should find the shortest distance between them. If there is no solution for some pair you should print "Error".
For example:

Input	Result
8
0 A ROOT
1 B LEFT 0
2 C LEFT 1
3 D RIGHT 1
4 E RIGHT 0
5 F RIGHT 4
6 G LEFT 5
7 H RIGHT 5
3
A D
E E
G Z
4
0
ERROR
*/

import dataStructures.TreeNode;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
import java.util.NoSuchElementException;

class BNode<E> {

    public E info;
    public BNode<E> left;
    public BNode<E> right;

    static int LEFT = 1;
    static int RIGHT = 2;

    public BNode(E info) {
        this.info = info;
        left = null;
        right = null;
    }

    public BNode() {
        this.info = null;
        left = null;
        right = null;
    }

    public BNode(E info, BNode<E> left, BNode<E> right) {
        this.info = info;
        this.left = left;
        this.right = right;
    }

    @Override
    public String toString() {
        return "" + info;
    }
}

class BTree<E> {

    public BNode<E> root;

    public BTree() {
        root = null;
    }

    public BTree(E info) {
        root = new BNode<E>(info);
    }

    public void makeRoot(E elem) {
        root = new BNode<>(elem);
    }

    public void makeRootNode(BNode<E> node) {
        root = node;
    }

    public BNode<E> addChild(BNode<E> node, int where, E elem) {

        BNode<E> tmp = new BNode<E>(elem);

        if (where == BNode.LEFT) {
            if (node.left != null)  // veke postoi element
                return null;
            node.left = tmp;
        } else {
            if (node.right != null) // veke postoi element
                return null;
            node.right = tmp;
        }

        return tmp;
    }

    public BNode<E> addChildNode(BNode<E> node, int where, BNode<E> tmp) {

        if (where == BNode.LEFT) {
            if (node.left != null)  // veke postoi element
                return null;
            node.left = tmp;
        } else {
            if (node.right != null) // veke postoi element
                return null;
            node.right = tmp;
        }

        return tmp;
    }

    BNode<E> find(BNode<E> root, E elem) {
        if (root == null) return null;
        if (root.info.equals(elem)) return root;
        BNode<E> findLeft = find(root.left, elem);
        BNode<E> findRight = find(root.right, elem);
        if (findLeft != null) {
            return findLeft;
        } else {
            return findRight;
        }
    }
    private int getLevel(BNode<E> node, E data, int level) {
        if (node == null) {
            return -1;
        }

        if (node.info.equals(data)) {
            return level;
        }

        int tmplevel = getLevel(node.left, data, level + 1);

        if (tmplevel != -1) {
            return tmplevel;
        }

        return getLevel(node.right, data, level + 1);
    }

    public int getLevel(E data) {
        return getLevel(root, data, 0);
    }


    private BNode<E> findLCA(BNode<E> node, E n1, E n2) {
        // Base case: If the current node is null, return null.
        if (node == null) {
            return null;
        }

        // Check if the current node's data matches either of the two values 'n1' or 'n2'.
        if (node.info.equals(n1) || node.info.equals(n2)) {
            return node; // This node is LCA.
        }

        // Recursively search for the LCA in the left and right subtrees.
        BNode<E> leftLCA = findLCA(node.left, n1, n2);
        BNode<E> rightLCA = findLCA(node.right, n1, n2);

        // Determine the LCA based on the results from left and right subtrees.
        if (leftLCA != null && rightLCA != null) {
            return node; // LCA is the root of the subtrees
        }
        if (leftLCA == null && rightLCA == null) {
            return null; // not found in either subtree.
        }
        if (leftLCA != null) {
            return leftLCA; // LCA found in the left subtree.
        } else {
            return rightLCA; // LCA found in the right subtree.
        }
    }

    public int getDist(E n1, E n2) {
        // Check whether both nodes exist
        if (find(root, n1) == null || find(root, n2) == null)
            return -1;

        // Find their Lowest Common Ancestor
        BNode<E> lca = findLCA(root, n1, n2);

        // Calculate distances from LCA
        int d1 = getLevel(lca, n1, 0);
        int d2 = getLevel(lca, n2, 0);

        // Every edge has weight 2
        return (d1 + d2) * 2;
    }


}


interface Stack<E> {

    // Elementi na stekot se objekti od proizvolen tip.

    // Metodi za pristap:

    public boolean isEmpty();
    // Vrakja true ako i samo ako stekot e prazen.

    public E peek();
    // Go vrakja elementot na vrvot od stekot.

    // Metodi za transformacija:

    public void clear();
    // Go prazni stekot.

    public void push(E x);
    // Go dodava x na vrvot na stekot.

    public E pop();
    // Go otstranuva i vrakja elementot shto e na vrvot na stekot.
}

class ArrayStack<E> implements Stack<E> {
    private E[] elems;
    private int depth;

    @SuppressWarnings("unchecked")
    public ArrayStack(int maxDepth) {
        // Konstrukcija na nov, prazen stek.
        elems = (E[]) new Object[maxDepth];
        depth = 0;
    }


    public boolean isEmpty() {
        // Vrakja true ako i samo ako stekot e prazen.
        return (depth == 0);
    }


    public E peek() {
        // Go vrakja elementot na vrvot od stekot.
        if (depth == 0)
            throw new NoSuchElementException();
        return elems[depth - 1];
    }


    public void clear() {
        // Go prazni stekot.
        for (int i = 0; i < depth; i++) elems[i] = null;
        depth = 0;
    }


    public void push(E x) {
        // Go dodava x na vrvot na stekot.
        elems[depth++] = x;
    }


    public E pop() {
        // Go otstranuva i vrakja elementot shto e na vrvot na stekot.
        if (depth == 0)
            throw new NoSuchElementException();
        E topmost = elems[--depth];
        elems[depth] = null;
        return topmost;
    }
}

@SuppressWarnings("unchecked")
public class NodeDistance {

    public static void main(String[] args) throws Exception {
        int i, j, k;
        int index;
        String action;

        String line;

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int N = Integer.parseInt(br.readLine());

        BNode<String>[] nodes = new BNode[N];
        BTree<String> tree = new BTree<String>();

        for (i = 0; i < N; i++)
            nodes[i] = new BNode<String>();

        for (i = 0; i < N; i++) {
            line = br.readLine();
            st = new StringTokenizer(line);
            index = Integer.parseInt(st.nextToken());
            nodes[index].info = st.nextToken();
            action = st.nextToken();
            if (action.equals("LEFT")) {
                tree.addChildNode(nodes[Integer.parseInt(st.nextToken())], BNode.LEFT, nodes[index]);
            } else if (action.equals("RIGHT")) {
                tree.addChildNode(nodes[Integer.parseInt(st.nextToken())], BNode.RIGHT, nodes[index]);
            } else {
                // this node is the root
                tree.makeRootNode(nodes[index]);
            }
        }


        int cases = Integer.parseInt(br.readLine());
        for (int l = 0; l < cases; l++) {
            String split[] = br.readLine().split(" +");
            String from = split[0];
            String to = split[1];

            // Vasiot kod ovde
            int distance = tree.getDist(from, to);
            if (distance == -1) {
                System.out.println("Error");
            } else {
                System.out.println(distance);
            }


        }
        br.close();


    }

}
