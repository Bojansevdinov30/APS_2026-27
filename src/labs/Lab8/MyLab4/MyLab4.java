package labs.Lab8.MyLab4;
/*Една база на податоци чува индекс на записите според нивниот ID. Записите се додаваат во индексот еден по еден, по дадениот редослед: првиот запис станува почеток на индексот, а секој следен се споредува почнувајќи од почетокот – ако неговиот ID е помал, продолжува лево, ако е поголем, продолжува десно, сè додека не најде слободно место. Ако запис со ист ID веќе постои, новиот се игнорира.

Некои записи се бришат од базата. Кога се брише запис кој има записи и лево и десно под себе, на неговото место се става записот со најмал ID од десната страна под него. Кога се брише запис со најмногу една страна, на неговото место се качува таа страна. Ако запис со дадениот ID не постои, не се прави ништо. По сите бришења да се испечати индексот во preorder редослед и бројот на нивоа на индексот.

Влез: Во првата линија е даден бројот на записи N, а во втората линија N цели броеви – ID-ата на записите по редоследот на додавање. Потоа е даден бројот на бришења M, а во следните M линии по едно ID за бришење.

Излез: Во првата линија ID-ата на преостанатите записи во preorder редослед, одделени со празно место, или PRAZNO ако не останал ниту еден запис. Во втората линија бројот на нивоа на индексот (празен индекс има 0 нивоа).

Објаснување на првиот пример: Записот 2 има записи и лево (1) и десно (5), па на негово место се става најмалиот ID од десната страна, 3. Записот 19 има само лево (13), па 13 се качува на негово место. Индексот сега е: 8, под него 3 и 11, под 3 се 1 и 5, под 5 десно е 6, под 11 десно е 13. Preorder: 8 3 1 5 6 11 13, а индексот има 4 нивоа (8 → 3 → 5 → 6).

Текст од втората слика:

For example:

Input:

9
8 2 11 1 5 19 3 6 13
2
2
19

Result:

8 3 1 5 6 11 13
4*/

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

    public BNode<E> getRoot() {
        return root;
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
        if (t == null)
            return null;

        if (t.left == null)
            return t;

        return findMin(t.left);
    }

    // Preorder: Root -> Left -> Right
    public void preorder(BNode<E> node) {
        if (node != null) {
            System.out.print(node.info + " ");
            preorder(node.left);
            preorder(node.right);
        }
    }

    // Number of levels in the tree
    public int height(BNode<E> node) {
        if (node == null)
            return 0;

        return 1 + Math.max(height(node.left), height(node.right));
    }
}

public class MyLab4 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        BinarySearchTree<Integer> bst = new BinarySearchTree<>();

        for (int i = 0; i < n; i++) {
            bst.insert(sc.nextInt());
        }

        int m = sc.nextInt();

        for (int i = 0; i < m; i++) {
            bst.remove(sc.nextInt());
        }

        if (bst.getRoot() == null) {
            System.out.println("PRAZNO");
        } else {
            bst.preorder(bst.getRoot());
            System.out.println();
        }

        System.out.println(bst.height(bst.getRoot()));

        sc.close();
    }
}
