package dadeniVezbi.courses2026_27.Trees.DepthOfElementT;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;

/*Дадено ви е бинарно пребарувачко дрво со N цели броеви.

Напишете функција со која за бинарно пребарувачко дрво и избран елемент Т од дрвото:

ќе најдете на која длабочина се наоѓа елементот T во дрвото
Ќе треба да ја искористите таа функција Q пати при градењето на дрвото.

Влезот ќе содржи N+Q редови од видот

insert value - Треба да ја вметнете вредноста value во дрвото.

ask value - Треба да одговорите на која длабочина во дрвото се наоѓа јазелот со вредност value

Пример и структура на влезот:

Влез

Објаснување

Излез


10 7
insert 6
insert 3
insert 7
ask 3
ask 6
insert 4
insert 1
insert 2
insert 5
insert 9
ask 3
ask 9
insert 8
insert 10
ask 8
ask 4
ask 5
Прикажано е изгледот на дрвото при секое од 7те прашања во влезот






2
1
2
3
4
3
4
*/
class BNode<E> {
    public E info;
    public BNode<E> left;
    public BNode<E> right;
    public static int LEFT = 1;
    public static int RIGHT = 2;
    public BNode<E> parent; // add a parent field in BNode

    public BNode(E info) {
        this.info = info;
        left = null;
        right = null;
        this.parent = null;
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

    public BNode(E info, BNode<E> parent) { // create a new constructor in BNode
        this.info = info;
        left = null;
        right = null;
        this.parent = parent;
    }

    public E getInfo() {
        return info;
    }

    public void setInfo(E info) {
        this.info = info;
    }

    public BNode<E> getLeft() {
        return left;
    }

    public void setLeft(BNode<E> left) {
        this.left = left;
    }

    public BNode<E> getRight() {
        return right;
    }

    public void setRight(BNode<E> right) {
        this.right = right;
    }

    public static int getLEFT() {
        return LEFT;
    }

    public static void setLEFT(int LEFT) {
        BNode.LEFT = LEFT;
    }

    public static int getRIGHT() {
        return RIGHT;
    }

    public static void setRIGHT(int RIGHT) {
        BNode.RIGHT = RIGHT;
    }

}

class BinarySearchTree<E extends Comparable<E>> {
    // prebaruvanje e O(logn) ako e balansirano, inace e O(n)
    // vmetnuvanje e O(logn)
    // brisenje e O(logn)
    private BNode<E> root;

    public BinarySearchTree() {
        root = null;
    }

    public void makeEmpty() {
        root = null;
    }

    /**
     * Internal method to insert into a subtree.
     *
     * @param x the item to insert.
     * @param t the node that roots the tree.
     * @return the new root.
     */
    private BNode<E> insert(E x, BNode<E> t) {
        // O(logn) complexity
        if (t == null) {
            t = new BNode<E>(x, null, null);
        } else if (x.compareTo(t.info) < 0) {
            t.left = insert(x, t.left);
        } else if (x.compareTo(t.info) > 0) {
            t.right = insert(x, t.right);
        } else ; // Duplicate; do nothing
        return t;
    }

    public void insert(E x) {
        root = insert(x, root);
    }

    private BNode<E> findMin(BNode<E> t) {
        if (t == null) {
            return null;
        } else if (t.left == null) {
            return t;
        }
        return findMin(t.left);
    }

    public E findMin() {
        return elementAt(findMin(root));
    }

    private BNode<E> findMax(BNode<E> t) {
        if (t == null) {
            return null;
        } else if (t.right == null) {
            return t;
        }
        return findMax(t.right);
    }

    public E findMax() {
        return elementAt(findMax(root));
    }

    private E elementAt(BNode<E> node) {
        return node.info;
    }

    private BNode<E> find(E x, BNode<E> t) {
        // O(logn) ako e balansirano, O(n) inaku e najlos
        if (t == null)
            return null;
        if (x.compareTo(t.info) < 0) {
            return find(x, t.left);
        } else if (x.compareTo(t.info) > 0) {
            return find(x, t.right);
        } else {
            return t; // Match
        }
    }

    public BNode<E> find(E x) {
        return find(x, root);
    }

    @SuppressWarnings("unchecked")
    private BNode<E> remove(Comparable x, BNode<E> t) {
        // O(logn) complexity
        if (t == null)
            return t; // Item not found; do nothing
        if (x.compareTo(t.info) < 0) {
            t.left = remove(x, t.left);
        } else if (x.compareTo(t.info) > 0) {
            t.right = remove(x, t.right);
        } else if (t.left != null && t.right != null) { // Two children
            t.info = findMin(t.right).info;
            t.right = remove(t.info, t.right);
        } else {
            if (t.left != null)
                return t.left;
            else
                return t.right;
        }
        return t;
    }

    public void remove(E x) {
        root = remove(x, root);
    }

    public BNode<E> getRoot() {
        return root;
    }

    public void setRoot(BNode<E> root) {
        this.root = root;
    }

    // This method calculates the height (maximum depth) of a binary tree rooted at 'node'.
    public int height(BNode<E> node) {
        // Base case: If the current node is null, the height is 0.
        if (node == null) {
            return 0;

        }

        // Recursively calculate the height of the left and right subtrees,
        // and return the maximum height plus 1 (to account for the current node).
        return 1 + Math.max(height(node.left), height(node.right));
    }

    // This method checks whether a binary tree rooted at 'node' is balanced.
    public boolean isBalanced(BNode<E> node) {
        int left_h, right_h;

        // Base case: If the current node is null, it's considered balanced.
        if (node == null) {
            return true;
        }

        // Calculate the heights of the left and right subtrees.
        left_h = height(node.left);
        right_h = height(node.right);

        // Check if the difference in heights of left and right subtrees is at most 1,
        // and both left and right subtrees are themselves balanced.
        if (Math.abs(left_h - right_h) <= 1 && isBalanced(node.left) && isBalanced(node.right)) {
            return true; // The tree rooted at 'node' is balanced.
        }

        return false; // The tree rooted at 'node' is not balanced.
    }

    public void print() {
        System.out.print(root.info); // temp example
    }


    // Private function for performing an inorder traversal and store the data in a list
    private void inorder(BNode<E> node, List<E> sortedInorder) {
        // Base case: If the current node is not null.
        if (node != null) {
            // Recursively traverse the left subtree.
            inorder(node.left, sortedInorder);

            // Add the data of the current node to the 'sortedInorder' list.
            sortedInorder.add(node.info);

            // Recursively traverse the right subtree.
            inorder(node.right, sortedInorder);
        }
    }

    // Public function to perform an inorder traversal starting from the root and store the result in a list.
    public void inorder(List<E> sortedInorder) {
        // Start the inorder traversal from the root of the tree.
        inorder(root, sortedInorder);
    }

    public int findHigher(BNode<Integer> node, int childId) {
        if (node == null) {
            return 0;
        }
        if (node.info > childId) {
            return 1 + findHigher(node.left, childId) + findHigher(node.right, childId);
        } else {
            return findHigher(node.left, childId) + findHigher(node.right, childId);
        }
    }

    void findRange(E a, E b) {
        List<E> result = new ArrayList<>();

        findRange(root, a, b, result);

        System.out.println(result.size());

        if (!result.isEmpty()) {
            for (int i = 0; i < result.size(); i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(result.get(i));
            }
            System.out.println();
        }
    }

    void findRange(BNode<E> node, E a, E b, List<E> result) {
        if (node == null) return;

        if (node.info.compareTo(a) > 0) {
            findRange(node.left, a, b, result);
        }

        if (node.info.compareTo(a) >= 0 &&
                node.info.compareTo(b) <= 0) {
            result.add(node.info);
        }

        if (node.info.compareTo(b) < 0) {
            findRange(node.right, a, b, result);
        }
    }

    int depth(BNode<E> node) {
        BNode<E> temp = root;
        int counter = 1;
        while (temp.info != node.info) {
            counter++;
            if(temp.info.compareTo(node.info) > 0) {
                temp  = temp.left;
            }else{
                temp  = temp.right;
            }
        }
        return counter;
    }

}

public class DepthOfElementT {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        for (int i = 0; i < n+q; i++) {
            String command = sc.next();
            if(Objects.equals(command, "insert")){
                bst.insert(sc.nextInt());
            }else if(command.equals("ask")){
                System.out.println(bst.depth(bst.find(sc.nextInt())));
            }
        }
    }
}
