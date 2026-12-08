package labs.Lab7;
import java.util.*;
/*A binary tree is given: every node has a unique name, and each node can have a left child, a right child, both, or neither.

The nodes should be printed level by level: the root is on level 0, its children are on level 1, their children are on level 2, and so on. Within each level, the nodes are printed from left to right.

Input: The first line contains the number of nodes N, and the second the name of the root. Each of the next N−1 lines contains upper lower side: node lower is the left child of node upper if side is L, or the right child if side is R (upper has always been mentioned before). Names are unique.

Output: For each level, on its own line, the names of the nodes on that level from left to right, separated by spaces.

Explanation of the first test case: The root A is alone on level 0: A. Its left child is B and its right child is C: B C. B has only a left child D and C has only a right child E, and since B is left of C: D E. D has only a right child F: F.

For example:

Input

6
A
A B L
A C R
B D L
C E R
D F R


Result

A
B C
D E
F*/
class BNode<E> {
    public E info;
    public BNode<E> left;
    public BNode<E> right;
    public BNode<E> parent;

    static int LEFT = 1;
    static int RIGHT = 2;

    public BNode(E info) {
        this.info = info;
        left = null;
        right = null;
        parent = null;
    }

    public BNode(E info, BNode<E> parent) {
        this.info = info;
        left = null;
        right = null;
        this.parent = parent;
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
        root = new BNode<E>(elem);
    }

    public BNode<E> addChild(BNode<E> node, int where, E elem) {
        BNode<E> tmp = new BNode<E>(elem, node);
        if (where == BNode.LEFT) {
            if (node.left != null) return null;
            node.left = tmp;
        } else {
            if (node.right != null) return null;
            node.right = tmp;
        }
        return tmp;
    }

    public void levelOrderTraversal() {
        Queue<BNode<E>> queue = new ArrayDeque<BNode<E>>();
        queue.add(root);
        while (!queue.isEmpty()) {
            int size =  queue.size();
            for (int i = 0; i < size; i++) {
                System.out.print(queue.peek().info + " ");
                if(queue.peek().left != null) queue.add(queue.peek().left);
                if(queue.peek().right != null) queue.add(queue.peek().right);
                queue.poll();
            }
            System.out.println();
        }
    }
}

public class MyLab2 {



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BTree<String> tree = new BTree<String>();
        Map<String, BNode<String>> nodes = new HashMap<>();

        int n = sc.nextInt();

        String rootValue = sc.next();
        tree.makeRoot(rootValue);
        nodes.put(rootValue, tree.root);

        for (int i = 1; i < n; i++) {
            String upper = sc.next(), lower = sc.next(), side = sc.next();
            BNode<String> upperNode = nodes.get(upper);
            int where = side.equals("L") ? BNode.LEFT : BNode.RIGHT;
            BNode<String> lowerNode = tree.addChild(upperNode, where, lower);
            nodes.put(lower, lowerNode);
        }
        tree.levelOrderTraversal();
    }
}
