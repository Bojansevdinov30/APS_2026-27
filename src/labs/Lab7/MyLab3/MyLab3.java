package labs.Lab7.MyLab3;
import java.util.*;
/*A binary tree is given: every node has a unique name, and each node can have a left child, a right child, both, or neither.

The task is to find how many nodes have no children, and how many nodes have exactly one child (on either side).

Input: The first line contains the number of nodes N, and the second the name of the root. Each of the next N−1 lines contains upper lower side: node lower is the left child of node upper if side is L, or the right child if side is R (upper has always been mentioned before). Names are unique.

Output: On one line, two numbers separated by a space: the number of nodes with no children, and the number of nodes with exactly one child.

Explanation of the first test case: The root A has two children, so it isn't counted. B has only a left child, C only a right child and D only a right child: 3 nodes with one child. E and F have no children: 2 nodes. The answer is 2 3.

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

2 3


In this example:

A → 2 children → not counted
B → 1 child (D) → count for "exactly one child"
C → 1 child (E) → count for "exactly one child"
D → 1 child (F) → count for "exactly one child"
E → 0 children → count for "no children"
F → 0 children → count for "no children"

Therefore:

Nodes with no children = 2
Nodes with exactly one child = 3

Output:

2 3*/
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

    public int countLeaves(BNode<E> node) {
        if(node == null) return 0;
        if(node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

    public int countOneChildNodes(BNode<E> node){
        if(node == null) return 0;
        if(node.left == null && node.right != null || node.left != null && node.right == null) return 1 + countOneChildNodes(node.left) + countOneChildNodes(node.right);
        else return countOneChildNodes(node.left) + countOneChildNodes(node.right);
    }
}

public class MyLab3 {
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
        System.out.println(tree.countLeaves(tree.root));
        System.out.println(tree.countOneChildNodes(tree.root));

    }
}