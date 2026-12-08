package labs.Lab7.MyLab5;

import java.util.*;
/*A binary tree is given: every node holds a unique integer, and each node can have a left child, a right child, both, or neither. The values are not arranged in any particular order in the tree.

The task is to print all values from the tree in increasing order.

Input: The first line contains the number of nodes N, and the second the value of the root. Each of the next N−1 lines contains upper lower side: node lower is the left child of node upper if side is L, or the right child if side is R (upper has always been mentioned before). Values are unique.

Output: On one line, all values from the tree in increasing order, separated by spaces.

Explanation of the first test case: The tree holds the values 8, 15, 3, 1, 20 and 6. Sorted from smallest to largest, they are 1 3 6 8 15 20.

For example:

Input

6
8
8 15 L
8 3 R
15 1 L
3 20 R
1 6 R


Result

1 3 6 8 15 20

What the task is actually asking

Unlike the previous problem, this tree is not necessarily a Binary Search Tree, and the values are not arranged in any order.

So the solution is simply:

Read all node values.
Collect them into a list/vector.
Sort the list.
Print the values in ascending order.

For the example, the tree contains:

8, 15, 3, 1, 20, 6


After sorting:

1 3 6 8 15 20


Output:

1 3 6 8 15 20*/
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

    public void inorderSorted(BNode<E> node) {
        ArrayList<E> list = new ArrayList<E>();
        inorderHelper(node, list);
        ArrayList<Integer> newlist = new  ArrayList<>();
        for (int i = 0; i < list.size(); i++) {
            newlist.add(Integer.parseInt((String)list.get(i)));
        }
        Collections.sort(newlist);
        for (int i = 0; i < list.size(); i++) {
            System.out.print(newlist.get(i) + " ");
        }

    }

    public void inorderHelper(BNode<E> node, ArrayList<E> list) {
        if (node == null) return;
        inorderHelper(node.left, list);
        list.add(node.info);
        inorderHelper(node.right, list);
    }
}

public class MyLab5 {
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
        tree.inorderSorted(tree.root);
    }
}
