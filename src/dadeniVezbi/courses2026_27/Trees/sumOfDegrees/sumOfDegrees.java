package dadeniVezbi.courses2026_27.Trees.sumOfDegrees;

import java.util.*;
/*Во следната задача треба да изградите бинарно дрво со N јазли, за кое ќе треба да одговорите на Q прашања од видот „која е сумата на степените во поддрвото на избран јазол“.

Секој јазол ќе има уникатно име. Името на коренот на дрвото секогаш ќе ви биде дадено прво.

Влезот ќе содржи N+Q редови од видот

root ime - Треба да го поставите коренот на дрвото да биде јазелот со име ime

add parent_name child_name - Треба да додадете дете јазел со име child_name на јазелот со име parent_name

ask node_name - Треба да го одговориме прашањето за поддрвото на јазелот со име node_name

Пример и структура на влезот:

Влез

Објаснување

Излез

11 9
root bravo
add bravo echo LEFT
add echo beard LEFT
ask beard
ask bravo
add bravo foxtrot RIGHT
add beard hotel LEFT
add beard india RIGHT
ask echo
add foxtrot golf LEFT
add golf juliet RIGHT
add india sierra RIGHT
ask foxtrot
ask bravo
ask beard
add echo mike RIGHT
add foxtrot tango RIGHT
ask echo
ask bravo
ask foxtrot
Прикажано е изгледот на дрвото при секоја од 4те групи прашања во влезот




0
2
3
2
8
3
5
10
3

*/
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

    public BNode<E> find(BNode<E> root, E elem) {
        if (root == null) return null;
        if (root.info.equals(elem)) return root;
        BNode<E> resultLeft = find(root.left, elem);
        BNode<E> resultRight = find(root.right, elem);
        if(resultLeft != null){
            return resultLeft;
        }else{
            return resultRight;
        }
    }
    public int sumOfDegrees(BNode<E> node){
        if (node == null) return 0;
        if(node.left == null && node.right == null) return 0;
        if(node.left != null && node.right == null || node.right != null && node.left == null){
            return 1 + sumOfDegrees(node.left) + sumOfDegrees(node.right);
        }
        return 2 + sumOfDegrees(node.left) + sumOfDegrees(node.right);
    }

}

public class sumOfDegrees {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        sc.nextLine();

        BTree<String> tree = new BTree<>();

        for (int i = 0; i < n + q; i++) {
            String[] tokens = sc.nextLine().split(" ");
            if (Objects.equals(tokens[0], "root")) {
                tree.makeRoot(tokens[1]);
            } else if (Objects.equals(tokens[0], "add")) {
                String parent_index = tokens[1];
                String child_index = tokens[2];
                int where = 0;
                if(Objects.equals(tokens[3], "LEFT")){
                    where = 1;
                }else{
                    where = 2;
                }
                tree.addChild(tree.find(tree.root, parent_index), where, child_index);
            } else if (Objects.equals(tokens[0], "ask")) {
                BNode<String> node = tree.find(tree.root, tokens[1]);
                System.out.println(tree.sumOfDegrees(node));
            }


        }
    }
}

