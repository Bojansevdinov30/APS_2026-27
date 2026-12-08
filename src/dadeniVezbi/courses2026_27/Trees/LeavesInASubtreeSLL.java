package dadeniVezbi.courses2026_27.Trees;
/*In the following task you need to build an unordered (general) tree with N nodes, for which you will need to answer Q questions of the type "how many leaves does the subtree of a selected node have".

Each node will have a unique index from 1 to N. The root of the tree will always have an index 1. All children will have indices greater than the parent indices.

The input will contain N+Q rows of the type

root 1 - You need to set the root of the tree to be the node with index 1

add parent_index child_index - You need to add a child node with index child_index to the node with index parent_index

ask node_index - You need to answer how many leaves are in the subtree of the node with index node_index

Example and structure of the input:

Input

Explanation

Output

11 5
root 1
add 1 2
add 2 3
ask 1
add 1 4
add 2 5
add 3 6
ask 2
add 3 7
ask 1
add 1 8
add 4 9
add 2 10
add 4 11
ask 2
ask 1

The tree view is shown for each of the 5 questions in the input

question 1


question 1: ask 1: In the subtree of node 1 there is 1 leaf.
question 2: ask 2: In the subtree of node 2 there are 2 leaves.
question 3: ask 1: In the subtree of node 1 there are 4 leaves.
Question 4: ask 2: In the subtree of node 2 there are 4 leaves
Question 5: ask 1: In the subtree of node 1 there are 7 sheets
1
2
4
4
7

For example:

Input	Result
11 5
root 1
add 1 2
add 2 3
ask 1
add 1 4
add 2 5
add 3 6
ask 2
add 3 7
ask 1
add 1 8
add 4 9
add 2 10
add 4 11
ask 2
ask 1
1
2
4
4
7*/

import java.util.*;

interface Tree<E> {
    public Node<E> root();

    public Node<E> parent(Node<E> node);

    public int childCount(Node<E> node);

    public void makeRoot(E elem);

    public Node<E> addChild(Node<E> node, E elem);

    public void remove(Node<E> node);

    public Iterator<E> children(Node<E> node);

    public interface Node<E> {
        public E getElement();

        public void setElement(E elem);

        public Node<E> getParent();

        public Node<E> getFirstChild();

        public Node<E> getSibling();
    }
}

class SLLTree<E> implements Tree<E> {

    class SLLNode<P> implements Tree.Node<P> {
        SLLNode<P> parent, sibling, firstChild;
        P element;

        public SLLNode(P o) {
            element = o;
            parent = sibling = firstChild = null;
        }

        public P getElement() {
            return element;
        }

        public void setElement(P o) {
            element = o;
        }

        public SLLNode<P> getParent() {
            return parent;
        }

        public void setParent(SLLNode<P> parent) {
            this.parent = parent;
        }

        public SLLNode<P> getSibling() {
            return sibling;
        }

        public void setSibling(SLLNode<P> sibling) {
            this.sibling = sibling;
        }

        public SLLNode<P> getFirstChild() {
            return firstChild;
        }

        public void setFirstChild(SLLNode<P> firstChild) {
            this.firstChild = firstChild;
        }
    }

    protected SLLNode<E> root;

    public SLLTree() {
        root = null;
    }

    public Tree.Node<E> root() {
        return root;
    }

    public Tree.Node<E> parent(Tree.Node<E> node) {
        return ((SLLNode<E>) node).parent;
    }

    public int childCount(Tree.Node<E> node) {
        SLLNode<E> tmp = ((SLLNode<E>) node).firstChild;
        int num = 0;
        while (tmp != null) {
            tmp = tmp.sibling;
            num++;
        }
        return num;
    }

    public void makeRoot(E elem) {
        root = new SLLNode<E>(elem);
    }

    public Tree.Node<E> addChild(Tree.Node<E> node, E elem) {
        SLLNode<E> tmp = new SLLNode<E>(elem);
        SLLNode<E> curr = (SLLNode<E>) node;
        tmp.sibling = curr.firstChild;
        curr.firstChild = tmp;
        tmp.parent = curr;
        return tmp;
    }

    public void remove(Tree.Node<E> node) {
        SLLNode<E> curr = (SLLNode<E>) node;
        if (curr.parent != null) {
            if (curr.parent.firstChild == curr) {
                curr.parent.firstChild = curr.sibling;
            } else {
                SLLNode<E> tmp = curr.parent.firstChild;
                while (tmp.sibling != curr) tmp = tmp.sibling;
                tmp.sibling = curr.sibling;
            }
        } else {
            root = null;
        }
    }

    class SLLTreeIterator<T> implements Iterator<T> {
        SLLNode<T> current;

        public SLLTreeIterator(SLLNode<T> node) {
            current = node;
        }

        public boolean hasNext() {
            return current != null;
        }

        public T next() {
            if (current == null) throw new NoSuchElementException();
            SLLNode<T> tmp = current;
            current = current.sibling;
            return tmp.getElement();
        }
    }

    public Iterator<E> children(Tree.Node<E> node) {
        return new SLLTreeIterator<E>(((SLLNode<E>) node).firstChild);
    }

    public Tree.Node<E> find(Tree.Node<E> root, E elem) {
        if(root == null){
            return null;
        }
        if (root.getElement().equals(elem)) return root;
        SLLNode<E> tmp = ((SLLNode<E>) root).firstChild;
        while (tmp != null) {
            Tree.Node<E> result = find(tmp, elem);
            if(result != null) return result;
            tmp = tmp.sibling;
        }
        return null;
    }

    public int countLeaves(Tree.Node<E> node) {
        if(node == null) return 0;
        if(node.getFirstChild() == null) return 1;
        Tree.Node<E> tmp = ((SLLNode<E>) node).firstChild;
        int count = 0;
        while (tmp != null) {
            count+= countLeaves(tmp);
            tmp = tmp.getSibling();
        }
        return count;
    }


}

public class LeavesInASubtreeSLL {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int q = sc.nextInt();
        sc.nextLine();
        SLLTree<Integer> tree = new SLLTree<Integer>();

        for (int i = 0; i < n+q; i++) {
            String[] tokens = sc.nextLine().split(" ");
            if (Objects.equals(tokens[0], "root")) {
                tree.makeRoot(Integer.parseInt(tokens[1]));
            } else if (Objects.equals(tokens[0], "add")) {
                int parent_index = Integer.parseInt(tokens[1]);
                int child_index = Integer.parseInt(tokens[2]);
                tree.addChild(tree.find(tree.root, parent_index), child_index);
            }else if(Objects.equals(tokens[0], "ask")){
                Tree.Node<Integer> node = tree.find(tree.root, Integer.parseInt(tokens[1]));
                System.out.println(tree.countLeaves(node));
            }


        }

    }

}
