package labs.Lab6;
/*You are given N GPGPU clusters, each with a unique name and at least four NVIDIA 5080 GPUs. Each GPU has a total VRAM capacity of 16 GB. Each cluster is described by a sequence of integers giving the currently occupied VRAM of its GPUs, in GB. Each value belongs to the interval [0, 16].

Each cluster has a non-negative integer threshold X, expressed in GB. Calculate the difference between the combined occupied VRAM of the two most occupied GPUs and that of the two least occupied GPUs. If this difference is greater than X, the cluster's status is UNBALANCED. Otherwise, its status is BALANCED.

Then M queries are given, each containing a cluster name. For each query, print that cluster's status on a separate line, in query order. Each cluster is defined once, every queried cluster exists, and there is at least one query. Queries do not change the cluster states.

Selecting GPUs: Select four distinct GPUs: the two with the highest and the two with the lowest occupied memory. Equal values count separately because they belong to different GPUs. If the difference equals X, the status is BALANCED.

Example test case explained: The example test case contains three clusters. For cuda-0, occupied memory is 2, 3, 6, 4 GB and X = 5. For gpgpu-1, the values are 0, 0, 16, 16 GB and X = 10.

Queries and output in the example test case: The queries are cuda-0 and gpgpu-1. In cuda-0, the two most occupied GPUs use 6 and 4 GB, and the two least occupied use 2 and 3 GB. The difference is

(6+4)−(2+3)=5 GB(6 + 4) - (2 + 3) = 5 \text{ GB}(6+4)−(2+3)=5 GB

This equals X, so the answer is BALANCED. The query for gpgpu-1 is answered analogously with UNBALANCED. The two output lines are BALANCED and UNBALANCED.

Input

The first line contains the number of clusters, N.

Two lines follow for each cluster:

The first contains the cluster name followed by its GPUs' occupied VRAM values, separated by spaces.
The second contains that cluster's value of X.

Next comes M, followed by M lines containing the queried cluster names.

N and M are positive. Cluster names do not contain spaces.

Output

For each query, print only the appropriate status:

UNBALANCED
BALANCED

Print each answer on a separate line, without the cluster name.*/

import java.util.*;

public class MyLab3 {

    static class Cluster {
        int x;
        ArrayList<Integer> occupied;

        public Cluster(int x, ArrayList<Integer> occupied) {
            this.x = x;
            this.occupied = occupied;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = Integer.parseInt(sc.nextLine());

        HashMap<String, Cluster> map = new HashMap<>();

        // Read clusters
        for (int i = 0; i < n; i++) {

            String[] parts = sc.nextLine().trim().split("\\s+");

            String name = parts[0];

            ArrayList<Integer> occupied = new ArrayList<>();

            for (int j = 1; j < parts.length; j++) {
                occupied.add(Integer.parseInt(parts[j]));
            }

            int x = Integer.parseInt(sc.nextLine().trim());

            map.put(name, new Cluster(x, occupied));
        }

        int m = Integer.parseInt(sc.nextLine());

        // Process queries
        for (int i = 0; i < m; i++) {

            String name = sc.nextLine();

            Cluster c = map.get(name);

            int min1 = Integer.MAX_VALUE;
            int min2 = Integer.MAX_VALUE;

            int max1 = Integer.MIN_VALUE;
            int max2 = Integer.MIN_VALUE;

            for (int v : c.occupied) {

                // Find two smallest
                if (v < min1) {
                    min2 = min1;
                    min1 = v;
                }
                else if (v < min2) {
                    min2 = v;
                }

                // Find two largest
                if (v > max1) {
                    max2 = max1;
                    max1 = v;
                }
                else if (v > max2) {
                    max2 = v;
                }
            }

            int difference = (max1 + max2) - (min1 + min2);

            if (difference > c.x) {
                System.out.println("UNBALANCED");
            }
            else {
                System.out.println("BALANCED");
            }
        }
    }
}
