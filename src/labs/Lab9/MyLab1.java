package labs.Lab9;

import dataStructures.AdjacencyListGraph;

import java.util.Map;
import java.util.Scanner;

/*Given a network of letters and a word, determine whether the word can be formed by traversing consecutive connected letters in the network. Each letter appears only once in the network, and the same letter may be reused multiple times along the path.

Input: The first line contains the number of connections between letters, M. The next M lines each contain a pair of letters representing an undirected connection between them. The last line contains the target word to be formed.


Output: true if the word can be formed, otherwise false

Example:

Input:

6
A B
A E
B C
E S
S C
B S
SEA


Output: true

For example:

Input	Result
6
A B
A E
B C
E S
S C
B S
SEA
true
2
A B
D C
ABCD
false
*/
public class MyLab1 {

    public static boolean isPossible(AdjacencyListGraph<String> graph, String target) {

        if (target.isEmpty()) {
            return true;
        }

        // Find a vertex matching the first character
        String first = String.valueOf(target.charAt(0));

        for (String vertex : graph.getAdjacencyList().keySet()) {

            if (vertex.equals(first)) {

                if (dfs(graph, vertex, target, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private static boolean dfs(
            AdjacencyListGraph<String> graph,
            String current,
            String target,
            int index) {

        // We successfully matched the entire word
        if (index == target.length() - 1) {
            return true;
        }

        // What character must come next?
        String next = String.valueOf(target.charAt(index + 1));

        // Check all neighbours of the current vertex
        for (String neighbor : graph.getNeighbors(current)) {

            if (neighbor.equals(next)) {

                if (dfs(graph, neighbor, target, index + 1)) {
                    return true;
                }
            }
        }

        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        for (int i = 0; i < n; i++) {
            String a = sc.next();
            String b = sc.next();
            graph.addVertex(a);
            graph.addVertex(b);
            graph.addEdge(a, b);
            graph.addEdge(b, a);
        }

        String target = sc.next();
        System.out.println(isPossible(graph, target));


    }
}
