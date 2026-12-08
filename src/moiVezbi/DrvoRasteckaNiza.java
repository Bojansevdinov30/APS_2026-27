package moiVezbi;

import dataStructures.BNode;
/*modifikacija na zadacata od 2020 so poveke vidovi*/
public class DrvoRasteckaNiza {

    // naogjame najdolga rastecka pateka vo drvo
    public static int maxLength = 0;
    public static void findMaxLength(BNode<Integer> node, int currentLength) {
        if (node == null) {
            return;
        }


        if (node.parent != null && node.info > node.parent.info) {
            currentLength++;
        } else {
            currentLength = 1;
        }

        maxLength = Math.max(maxLength, currentLength);

        findMaxLength(node.left, currentLength);
        findMaxLength(node.right, currentLength);
    }


    // longest increasing path anywhere in the tree
    static class Result {
        int inc;
        int dec;

        Result(int inc, int dec) {
            this.inc = inc;
            this.dec = dec;
        }
    }

    public static int maxLength2 = 0;

    public static Result findLongest(BNode<Integer> node) {

        if (node == null) {
            return new Result(0, 0);
        }

        Result left = findLongest(node.left);
        Result right = findLongest(node.right);

        int inc = 1;
        int dec = 1;

        // Increasing when moving down
        if (node.left != null && node.left.info > node.info) {
            inc = Math.max(inc, left.inc + 1);
        }

        if (node.right != null && node.right.info > node.info) {
            inc = Math.max(inc, right.inc + 1);
        }

        // Decreasing when moving down
        if (node.left != null && node.left.info < node.info) {
            dec = Math.max(dec, left.dec + 1);
        }

        if (node.right != null && node.right.info < node.info) {
            dec = Math.max(dec, right.dec + 1);
        }

        maxLength2 = Math.max(maxLength2, inc + dec - 1);

        return new Result(inc, dec);
    }

    // maximum sum from root to leaf
    public static int maxSum = Integer.MIN_VALUE;
    public static void findMaxSum(BNode<Integer> node, int currentSum) {
        if (node == null) {
            return;
        }

        currentSum += node.info;

        // Check if we reached a leaf
        if (node.left == null && node.right == null) {
            maxSum = Math.max(maxSum, currentSum);
            return;
        }

        findMaxSum(node.left, currentSum);
        findMaxSum(node.right, currentSum);
    }

    // max sum from anywhere
    public static int maxSum2 = Integer.MIN_VALUE;
    public static int maxGain(BNode<Integer> node) {
        if (node == null) {
            return 0;
        }

        int leftGain = Math.max(0, maxGain(node.left));
        int rightGain = Math.max(0, maxGain(node.right));

        // Maximum path passing through this node
        int currentSum = node.info + leftGain + rightGain;

        maxSum2 = Math.max(maxSum2, currentSum);

        // Return the best downward path
        return node.info + Math.max(leftGain, rightGain);
    }

    public static void main(String[] args) {

    }
}
