package labs.Lab7;
/*Мрежата на еден кампус е организирана хиерархиски: на врвот е главниот рутер, а под секој уред може да има приклучено произволен број други уреди.

Пред одржување на даден уред, администраторот сака да знае: на колку скокови е уредот од главниот рутер (самиот рутер е на 0), колку уреди ќе останат без мрежа ако уредот се исклучи (самиот уред и сите уреди што се приклучени под него, директно или индиректно), и колку скокови има од уредот до најдалечниот уред под него (0 ако нема ништо под него). Дадени се Q такви барања.

Влез: Во првата линија е даден бројот на уреди N, а во втората името на главниот рутер. Во секоја од следните N-1 линии се дадени над под: уредот под е приклучен под уредот над (кој е секогаш претходно спомнат). Потоа е даден бројот на барања Q, а во следните Q линии по едно име на уред. Имињата се единствени.

Излез: За секое барање, во посебна линија, три броја одделени со празно место: бројот на скокови од главниот рутер, бројот на уреди без мрежа и бројот на скокови до најдалечниот уред под него.

Објаснување на првиот пример: Рутерот Koren е на 0 скокови, ако се исклучи целата мрежа од 7 уреди останува без мрежа, а најдалечниот уред под него е F, 3 скока подолу: 0 7 3. A е на 1 скок, под него се C, E и (преку C) F, вкупно 4 уреди со него, а F е 2 скока под него: 1 4 2. F е на 3 скока и нема ништо под себе: 3 1 0. B е на 1 скок и под него е само D: 1 2 1.

A campus network is organised hierarchically: the main router is at the top, and any number of other devices can be connected under each device.

Before maintenance on a device, the administrator wants to know: how many hops the device is from the main router (the router itself is 0), how many devices will be left without network if the device is switched off (the device itself and all devices connected under it, directly or indirectly), and how many hops it is from the device to the farthest device under it (0 if nothing is under it). Q such requests are given.

Input: The first line contains the number of devices N, and the second the name of the main router. Each of the next N-1 lines contains upper lower: device lower is connected under device upper (which has always been mentioned before). Then the number of requests Q is given, followed by Q lines, each with one device name. Names are unique.

Output: For each request, on its own line, three numbers separated by spaces: the number of hops from the main router, the number of devices left without network, and the number of hops to the farthest device under it.

Explanation of the first test case: Router Koren is 0 hops away, if it is switched off the whole network of 7 devices goes down, and the farthest device under it is F, 3 hops down: 0 7 3. A is 1 hop away, under it are C, E and (through C) F, 4 devices including itself, and F is 2 hops below it: 1 4 2. F is 3 hops away with nothing under it: 3 1 0. B is 1 hop away and only D is under it: 1 2 1.

For example:

Input	Result
7
Koren
Koren A
Koren B
A C
B D
A E
C F
4
Koren
A
F
B
0 7 3
1 4 2
3 1 0
1 2 1
*/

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

    public int getDistance(Tree.Node<E> current, SLLNode<E> root) {
        if (current == null) return 0;
        if (current == root) return 0;
        return 1 + getDistance(current.getParent(), root);
        /* Non recursive solution
        int distance = 0;

        while (node != null && node != root) {
            distance++;
            node = node.getParent();
        }
        */
    }

    public int numberOfChildren(Tree.Node<E> node) {
        if(node ==  null) return 0;
        int number = 1;
        SLLNode<E> tmp = ((SLLNode<E>) node).firstChild;
        while (tmp != null) {
            number += numberOfChildren(tmp);
            tmp = tmp.sibling;
        }
        return number;
    }

    public int getFurthestDown(Tree.Node<E> node) {
        if(node ==  null) return 0;
        int max = 0;
        SLLNode<E> tmp = ((SLLNode<E>) node).firstChild;
        while (tmp != null) {
            max = Math.max(max, getFurthestDown(tmp)+1);
            tmp = tmp.sibling;
        }
        return max;
    }
}

public class MyLab1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        SLLTree<String> tree = new SLLTree<String>();
        Map<String, Tree.Node<String>> nodes = new HashMap<>();

        String rootValue = sc.next();
        tree.makeRoot(rootValue);
        nodes.put(rootValue, tree.root);

        for (int i = 1; i < n; i++) {
            String parentValue = sc.next();
            String childValue = sc.next();
            Tree.Node<String> child = tree.addChild(nodes.get(parentValue), childValue);
            nodes.put(childValue, child);
        }
        int q = sc.nextInt();
        for (int i = 0; i < q; i++) {
            Tree.Node<String> node = nodes.get(sc.next());
            // vashiot kod ovde
            System.out.print(tree.getDistance(node, tree.root) + " ");
            System.out.print(tree.numberOfChildren(node) + " ");
            System.out.print(tree.getFurthestDown(node));
            System.out.println();
        }
    }
}
