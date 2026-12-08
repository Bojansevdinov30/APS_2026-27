package labs.Lab7.MyLab4;

import java.util.*;

/*A binary tree is given: every node holds a unique integer, and each node can have a left child, a right child, both, or neither.

The task is to check whether the values are strictly increasing when the tree is read from left to right. Reading starts at the leftmost node of the tree and ends at the rightmost node. For every node, all nodes in its left subtree come before it, and all nodes in its right subtree come after it.

Input: The first line contains the number of nodes N, and the second the value of the root. Each of the next N−1 lines contains upper lower side: node lower is the left child of node upper if side is L, or the right child if side is R (upper has always been mentioned before). Values are unique.

Output: On one line, YES if the values are strictly increasing from left to right, or NO otherwise.

Explanation of the first test case: Reading from left to right gives 1 3 4 6 8 10 14. It starts at the leftmost node 1 and ends at the rightmost node 14, and every value is greater than the one before it, so the answer is YES.

For example:

Input

7
8
8 3 L
8 10 R
3 1 L
3 6 R
10 14 R
6 4 L


Result

YES


This is equivalent to:

Perform an inorder traversal (Left → Root → Right).
Check whether the resulting sequence is strictly increasing.
If yes, print YES; otherwise print NO.

For the example:

        8
      /   \
     3    10
    / \     \
   1   6    14
      /
     4


Inorder traversal:

1 3 4 6 8 10 14


Since:

1 < 3 < 4 < 6 < 8 < 10 < 14


the output is:

YES*/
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

    public void inorder(BNode<E> node) {
        ArrayList<E> list = new ArrayList<E>();
        boolean correct = true;
        inorderHelper(node, list);
        for (int i = 1; i < list.size(); i++) {
            if (Integer.parseInt((String) list.get(i - 1)) >= Integer.parseInt((String) list.get(i))) {
                correct = false;
                break;
            }
        }
        if (correct) {
            System.out.print("YES");
        } else {
            System.out.print("NO");
        }
    }

    public void inorderHelper(BNode<E> node, ArrayList<E> list) {
        if (node == null) return;
        inorderHelper(node.left, list);
        list.add(node.info);
        inorderHelper(node.right, list);
    }
}

public class MyLab4 {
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
        tree.inorder(tree.root);
    }
}