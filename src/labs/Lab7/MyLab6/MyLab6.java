package labs.Lab7.MyLab6;
/*A data centre network is organised hierarchically: the main (core) router is at the top, at most two devices (left and right) can be connected under each device, and devices with nothing connected under them are servers.

The data centre is split into two halves: the left half (the device connected on the left of the main router and everything under it) and the right half. The administrator wants to know how many devices and how many servers each half has, and which half is larger. The main router belongs to neither half. If a half does not exist, it has 0 devices and 0 servers.

Input: The first line contains the number of devices N. The second line contains the name of the main router. Each of the next N-1 lines contains upper lower side: device lower is connected under device upper, on the left (L) or right (R) side. Device upper has always been mentioned before. Device names are unique (no spaces).

Output: The first line contains the number of devices and the number of servers in the left half. The second line contains the same for the right half. The third line contains LEVO, DESNO or ISTO, depending on which half has more devices.

Explanation of the first test case: The left half is D, B, A, C, E: 5 devices, of which A, C, E are servers (3). The right half is G, I, H, J: 4 devices, of which H, J are servers (2). The left half has more devices, so print LEVO.

For example:

Input	Result
10
F
F D L
D B L
B A L
B C R
D E R
F G R
G I R
I H L
I J R
5 3
4 2
LEVO
*/
import java.util.*;

class BNode<E> {
    public E info;
    public BNode<E> left;
    public BNode<E> right;
    public BNode<E> parent;

    static int LEFT = 1;
    static int RIGHT = 2;

    public BNode(E info) {
        this.info = info;
        this.parent = null;
        left = null;
        right = null;
    }

    public BNode(E info, BNode<E> parent) {
        this.info = info;
        this.parent = parent;
        left = null;
        right = null;
    }
}

class BTree<E> {
    public BNode<E> root;

    public BTree() {
        root = null;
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

    public int countDevices(BNode<E> node) {
        if(node == null) return 0;
        return 1 + countDevices(node.left) + countDevices(node.right);
    }

    public int countLeaves(BNode<E> node) {
        if(node == null) return 0;
        if(node.left == null && node.right == null) return 1;
        return countLeaves(node.left) + countLeaves(node.right);
    }

}

@SuppressWarnings("unchecked")
public class MyLab6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        BTree<String> tree = new BTree<String>();
        Map<String, BNode<String>> nodes = new HashMap<>();

        String rootValue = sc.next();
        tree.makeRoot(rootValue);
        nodes.put(rootValue, tree.root);

        for (int i = 1; i < n; i++) {
            String parentValue = sc.next();
            String childValue = sc.next();
            String side = sc.next();
            BNode<String> child = tree.addChild(nodes.get(parentValue),
                    side.equals("L") ? BNode.LEFT : BNode.RIGHT, childValue);
            nodes.put(childValue, child);
        }

        int devicesLeft = tree.countDevices(tree.root.left);
        int leavesLeft = tree.countLeaves(tree.root.left);
        int devicesRight = tree.countDevices(tree.root.right);
        int leavesRight = tree.countLeaves(tree.root.right);

        System.out.println(devicesLeft + " " + leavesLeft);
        System.out.println(devicesRight + " " + leavesRight);
        if(devicesLeft > devicesRight){
            System.out.println("LEVO");
        }else if(devicesRight > devicesLeft){
            System.out.println("DESNO");
        }else{
            System.out.println("ISTO");
        }

    }
}

