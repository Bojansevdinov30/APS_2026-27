package labs.Lab6;

import dataStructures.Array;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

/*You are given N GPGPU clusters, each with a unique name and at least four NVIDIA 5080 GPUs. Each GPU has a total VRAM capacity of 16 GB. Each cluster is described by a sequence of integers giving the currently occupied VRAM of its GPUs, in GB. Each value belongs to the interval [0, 16].

Each cluster has a positive integer X, representing the memory in GB required by a task. The task must run on one GPU.

If at least one GPU has at least X GB of free VRAM, the status is AVAILABLE.
If no individual GPU has enough free memory, but the combined free memory of all GPUs is at least X GB, the status is FRAGMENTED.
If even the combined free memory is less than X GB, the status is INSUFFICIENT.

Then M queries are given, each containing a cluster name. For each query, print that cluster's status on a separate line, in query order. Each cluster is defined once, every queried cluster exists, and there is at least one query. Queries do not change cluster states.

Fragmented memory: A GPU's free memory is 16 − occupied memory. Free memory on different GPUs cannot be combined to run the task. Enough total free memory therefore does not guarantee that the task fits on one GPU.

Example: For cuda-0, occupied memory is 8, 8, 8, 8 GB and X = 12. Each GPU has 16 − 8 = 8 GB free, for a total of 32 GB. There is enough free memory in total, but no individual GPU has 12 GB free, so the answer is FRAGMENTED. For gpgpu-1, the values are 0, 16, 16, 16 GB and X = 12. The first GPU has 16 GB free, so the answer is AVAILABLE.

Input

The first line contains the number of clusters, N.

Two lines follow for each cluster:

The first contains the cluster name followed by its GPUs' occupied VRAM values, separated by spaces.
The second contains that cluster's value of X.

Next comes M, followed by M lines containing the queried cluster names.

N and M are positive. Cluster names do not contain spaces.

Output

For each query, print only the appropriate status:

AVAILABLE
FRAGMENTED
INSUFFICIENT

Print each answer on a separate line, without the cluster name.

Sample Input 1
1
gpgpu-1 2 3 6 4
12
1
gpgpu-1

Sample Output 1
AVAILABLE
*/


import java.util.*;

public class MyLab2 {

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

            int x = c.x;
            long totalFree = 0;
            boolean available = false;

            for (int occupied : c.occupied) {

                int free = 16 - occupied;

                totalFree += free;

                if (free >= x) {
                    available = true;
                }
            }

            if (available) {
                System.out.println("AVAILABLE");
            }
            else if (totalFree >= x) {
                System.out.println("FRAGMENTED");
            }
            else {
                System.out.println("INSUFFICIENT");
            }
        }
    }
}

/*
public class MyLab2 {

    public static class Cluster {
        String cluster;
        int x;

        public Cluster(String cluster, int x) {
            this.cluster = cluster;
            this.x = x;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Cluster cluster1 = (Cluster) o;
            return x == cluster1.x && Objects.equals(cluster, cluster1.cluster);
        }

        @Override
        public int hashCode() {
            return Objects.hash(cluster, x);
        }

        public String getCluster() {
            return cluster;
        }

        public void setCluster(String cluster) {
            this.cluster = cluster;
        }

        public int getX() {
            return x;
        }

        public void setX(int x) {
            this.x = x;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        HashMap<String, ArrayList<Integer>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            String cluster = parts[0];
            int x = sc.nextInt();
            sc.nextLine();
            Cluster c = new Cluster(cluster, x);
            map.putIfAbsent(cluster, new ArrayList<>());
            for (int j = 1; j < parts.length; j++) {
                map.get(cluster).add(Integer.parseInt(parts[j]));
            }
            map.get(cluster).add(x);


        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String cluster = sc.nextLine();
            Integer[] list = map.get(cluster).toArray(new Integer[0]);
//            ArrayList<Integer> list = map.get(cluster);
//
//            for (int j = 0; j < list.size() - 1; j++) {
//                // ...
//            }
            int sum = 0;
            for (int j = 0; j < list.length-1; j++) {
                if(16 - list[j] >= list[list.length-1]){
                    System.out.println("AVAILABLE");
                    break;
                }
                sum += 16 - list[j];
                if(sum >= list[list.length-1]){
                    System.out.println("FRAGMENTED");
                    break;
                }
                if(j == list.length-2){
                    System.out.println("INSUFFICIENT");
                }


            }
        }


    }
}*/
