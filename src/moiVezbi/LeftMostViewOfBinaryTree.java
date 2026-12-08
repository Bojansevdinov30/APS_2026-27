package moiVezbi;

import dataStructures.BNode;

import java.util.*;

public class LeftMostViewOfBinaryTree {

    public static void leftMostView(BNode<Integer> root) {
        System.out.println(root.info + " ");
        Queue<BNode<Integer>> queue = new ArrayDeque<BNode<Integer>>();
        queue.add(root.left);
        queue.add(root.right);
        while (!queue.isEmpty()) {
            int i = 0;
            int length = queue.size();
            for (int j = 0; j < length; j++) {
                if (i == 0) {
                    System.out.println(queue.peek().info + " ");
                }
                if (queue.peek().left != null)
                    queue.add(queue.peek().left);
                if (queue.peek().right != null)
                    queue.add(queue.peek().right);
                queue.poll();
                i++;
            }
        }
    }

    public static BNode<Integer> find(BNode<Integer> start, Integer value) {
        if (start == null) {
            return null;
        }
        if (Objects.equals(start.info, value)) {
            return start;
        }
        BNode<Integer> levo = find(start.left, value);
        BNode<Integer> desno = find(start.right, value);

        if(levo != null){
            return levo;
        }else{
            return desno;
        }

    }

    /*
    9
root 1
add 2 1 1
add 3 1 2
add 4 2 1
add 5 2 2
add 8 4 1
add 6 3 1
add 7 3 2
add 9 6 2
    */

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        BTree<Integer> tree = new BTree<>();
        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] tokens = line.split(" ");
            if(Objects.equals(tokens[0], "root")){
                tree.makeRoot(Integer.parseInt(tokens[1]));
            }else if(Objects.equals(tokens[0], "add")){
                Integer value = Integer.parseInt(tokens[1]);
                Integer parent = Integer.parseInt(tokens[2]);
                Integer where = Integer.parseInt(tokens[3]);
                BNode<Integer> parentNode = find(tree.root, parent);
                tree.addChild(parentNode, where, value);
            }
        }
        leftMostView(tree.root);
    }


}
