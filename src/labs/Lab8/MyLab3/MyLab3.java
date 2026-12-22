package labs.Lab8.MyLab3;
import java.util.*;

class BNode<E extends Comparable<E>> {

    public E info;
    public BNode<E> left;
    public BNode<E> right;

    public BNode(E info) {
        this.info = info;
        left = null;
        right = null;
    }

    public BNode(E info, BNode<E> left, BNode<E> right) {
        this.info = info;
        this.left = left;
        this.right = right;
    }
}

class BinarySearchTree<E extends Comparable<E>> {

    private BNode<E> root;

    public BinarySearchTree() {
        root = null;
    }

    public void insert(E x) {
        root = insert(x, root);
    }

    public void remove(E x) {
        root = remove(x, root);
    }

    public E findMin() {
        return elementAt(findMin(root));
    }

    public E findMax() {
        return elementAt(findMax(root));
    }

    public BNode<E> find(E x) {
        return find(x, root);
    }

    public void makeEmpty() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void printTree() {
        if (isEmpty()) {
            System.out.println("Empty tree");
        } else {
            printTree(root);
        }
    }

    private E elementAt(BNode<E> t) {
        if (t == null)
            return null;
        return t.info;
    }

    private BNode<E> insert(E x, BNode<E> t) {
        if (t == null) {
            t = new BNode<E>(x, null, null);
        } else if (x.compareTo(t.info) < 0) {
            t.left = insert(x, t.left);
        } else if (x.compareTo(t.info) > 0) {
            t.right = insert(x, t.right);
        }
        return t;
    }

    private BNode<E> remove(E x, BNode<E> t) {
        if (t == null)
            return t;

        if (x.compareTo(t.info) < 0) {
            t.left = remove(x, t.left);
        } else if (x.compareTo(t.info) > 0) {
            t.right = remove(x, t.right);
        } else if (t.left != null && t.right != null) {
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

    private BNode<E> findMin(BNode<E> t) {
        if (t == null) {
            return null;
        } else if (t.left == null) {
            return t;
        }
        return findMin(t.left);
    }

    private BNode<E> findMax(BNode<E> t) {
        if (t == null) {
            return null;
        } else if (t.right == null) {
            return t;
        }
        return findMax(t.right);
    }

    private BNode<E> find(E x, BNode<E> t) {
        if (t == null)
            return null;

        if (x.compareTo(t.info) < 0) {
            return find(x, t.left);
        } else if (x.compareTo(t.info) > 0) {
            return find(x, t.right);
        } else {
            return t;
        }
    }

    private void printTree(BNode<E> t) {
        if (t != null) {
            printTree(t.left);
            System.out.println(t.info);
            printTree(t.right);
        }
    }

    public BNode<E> getRoot() {
        return root;
    }




}

@SuppressWarnings("unchecked")
public class MyLab3 {

    static void findClosest(BinarySearchTree<Integer> bst, int x) {
        Integer closestDiff = Integer.MAX_VALUE;
        BNode<Integer> closest = bst.getRoot();
        int result = findClosestHelper(bst.getRoot(), x, closest, closestDiff);
        if(result != -1){
            System.out.println(result);
        }else{
            System.out.println("NEMA");
        }
    }

    static int findClosestHelper(BNode<Integer> root, int x, BNode<Integer> closest, Integer closestDiff) {
        if (root == null) {
            return closest.info;
        }
        if (x - root.info <= closestDiff && x - root.info >=0) {
            closest = root;
            int left = findClosestHelper(root.left, x, closest, x - root.info);
            int right = findClosestHelper(root.right, x, closest, x - root.info);
            return Math.max(left, right);
        } else {
            int left = findClosestHelper(root.left, x, closest, closestDiff);
            int right = findClosestHelper(root.right, x, closest, closestDiff);
            if(left <= x && left >=0){
                return left;
            }else if(right <= x && left >=0){
                return right;
            }else{
                return -1;
            }
        }

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        BinarySearchTree<Integer> bst = new BinarySearchTree<>();
        for (int i = 0; i < n; i++) bst.insert(sc.nextInt());
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            int x = sc.nextInt();
            // vashiot kod ovde
            findClosest(bst, x);
        }

    }
}
