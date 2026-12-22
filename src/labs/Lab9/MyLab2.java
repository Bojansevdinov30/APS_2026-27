package labs.Lab9;
/*Given routers labeled from 0 to N-1 that are connected in a network, the failure of a specific router R may split the network into clusters that are no longer connected. Each router in a cluster is connected to at least one other router from that cluster, and isn't connected to any routers outside of that cluster. Determine the number of such clusters that consist of at least K routers that will form if router R fails.

Input: The first line contains the number of routers N. The next line contains the number of connections between the routers M, followed by M lines that specify which routers are connected with each connection. The next line contains the router R that failed. The last line contains the minimum cluster size K.

Output: The number of groups of at least K routers.

Example

Input:

5
4
0 1
1 2
2 3
2 4
1
2

Output:

1

Explanation: If router 1 fails, the network will split into two clusters: 0 and 2,3,4. Only the second has at least 2 routers.

Additional Test Examples

Example 1

Input:

5
4
0 1
1 2
2 3
2 4
1
2

Result:

1

Example 2

Input:

4
3
0 1
1 2
2 3
0
1

Result:

1*/
import dataStructures.AdjacencyListGraph;
import java.util.*;

public class MyLab2 {

    private static int dfs(
            AdjacencyListGraph<Integer> graph,
            int current,
            int failed,
            Set<Integer> visited) {

        visited.add(current);

        int count = 1;

        for (int neighbor : graph.getNeighbors(current)) {

            if (neighbor != failed && !visited.contains(neighbor)) {

                count += dfs(graph, neighbor, failed, visited);
            }
        }

        return count;
    }

    public static int countClusters(
            AdjacencyListGraph<Integer> graph,
            int n,
            int failed,
            int k) {

        Set<Integer> visited = new HashSet<>();

        int clusters = 0;

        for (int i = 0; i < n; i++) {

            if (i != failed && !visited.contains(i)) {

                int size = dfs(graph, i, failed, visited);

                if (size >= k && size >= 2) {
                    clusters++;
                }
            }
        }

        return clusters;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();

        // Add all routers, including isolated ones
        for (int i = 0; i < n; i++) {
            graph.addVertex(i);
        }

        // Add connections
        for (int i = 0; i < m; i++) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            graph.addEdge(a, b);
        }

        int failed = sc.nextInt();
        int k = sc.nextInt();

        System.out.println(countClusters(graph, n, failed, k));
    }
}