package dadeniVezbi.courses2026_27.Graphs.PoplaveniGradovi;
/*Given cities and roads that exist between them, some roads are flooded and cannot be used. This may cause the cities to split into groups that are no longer connected. Each city in a group is connected to at least one other city in the same group via accessible (non-flooded) roads and is not connected to cities outside the group. Determine how many such groups will exist in the event of a flood.



Input: The first line contains the number of roads M. The next M lines specify the cities connected with each road. In the next line, you're given the number of flooded roads k, followed by k lines which give the flooded roads.

Output: The number of groups of still connected cities.

Example:

Input:

6
London Paris
Paris Brussels
Brussels Amsterdam
London Brussels
Paris Berlin
Berlin Warsaw
2
Paris Berlin
London Brussels



Output: 2 (Explanation: If the roads Paris-Berlin and London-Brussels can't be used, the cities will be split into two groups: {London, Paris, Brussels, Amsterdam} and {Berlin, Warsaw}.)


For example:

Input	Result
6
London Paris
Paris Brussels
Brussels Amsterdam
London Brussels
Paris Berlin
Berlin Warsaw
2
Paris Berlin
London Brussels
2
5
Chicago Boston
Boston Philadelphia
Philadelphia Washington
Washington Atlanta
Atlanta Miami
2
Boston Philadelphia
Atlanta Miami
3*/

import java.util.*;
import java.util.Map.Entry;
import java.util.Stack;

class AdjacencyListGraph<T> {
    private Map<T, Set<T>> adjacencyList;

    public AdjacencyListGraph() {
        this.adjacencyList = new HashMap<>();
    }

    public Map<T, Set<T>> getAdjacencyList() {
        return adjacencyList;
    }

    // Add a vertex to the graph
    public void addVertex(T vertex) {
        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new HashSet<>());
        }
    }

    // Remove a vertex from the graph
    public void removeVertex(T vertex) {
        // Remove the vertex from all adjacency lists
        for (Set<T> neighbors : adjacencyList.values()) {
            neighbors.remove(vertex);
        }
        // Remove the vertex's own entry in the adjacency list
        adjacencyList.remove(vertex);
    }

    // Add an edge to the graph
    public void addEdge(T source, T destination) {
        addVertex(source);
        addVertex(destination);

        adjacencyList.get(source).add(destination);
        adjacencyList.get(destination).add(source); // for undirected graph
    }

    // Remove an edge from the graph
    public void removeEdge(T source, T destination) {
        if (adjacencyList.containsKey(source)) {
            adjacencyList.get(source).remove(destination);
        }
        if (adjacencyList.containsKey(destination)) {
            adjacencyList.get(destination).remove(source); // for undirected graph
        }
    }

    // Get all neighbors of a vertex
    public Set<T> getNeighbors(T vertex) {
        return adjacencyList.getOrDefault(vertex, new HashSet<>());
    }

    public void DFS(T startVertex) {
        Set<T> visited = new HashSet<>();
        DFSUtil(startVertex, visited);
    }

    private void DFSUtil(T vertex, Set<T> visited) {
        // Mark the current node as visited and print it
        visited.add(vertex);
        System.out.print(vertex + " ");

        // Recur for all the vertices adjacent to this vertex
        for (T neighbor : getNeighbors(vertex)) {
            if (!visited.contains(neighbor)) {
                DFSUtil(neighbor, visited);
            }
        }
    }


    public void DFSNonRecursive(T startVertex) {
        Set<T> visited = new HashSet<>();
        java.util.Stack<T> stack = new java.util.Stack<>();

        stack.push(startVertex);
        while (!stack.isEmpty()) {
            T vertex = stack.pop();
            if (!visited.contains(vertex)) {
                visited.add(vertex);
                System.out.print(vertex + " ");
                for (T neighbor : getNeighbors(vertex)) {
                    if (!visited.contains(neighbor)) {
                        stack.push(neighbor);
                    }
                }
            }
        }
    }

    public void BFS(T startVertex) {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();

        visited.add(startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            T vertex = queue.poll();
            System.out.print(vertex + " ");

            for (T neighbor : getNeighbors(vertex)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
        }
    }

    public int shortestPath(T startVertex, T endVertex) {
        Map<T, Integer> distances = new HashMap<T, Integer>();
        Queue<T> queue = new LinkedList<T>();

        distances.put(startVertex,0);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            T vertex = queue.poll();
            if (vertex.equals(endVertex)){
                return distances.get(vertex);
            }

            for (T neighbor : getNeighbors(vertex)) {
                if (!distances.containsKey(neighbor)) {
                    distances.put(neighbor, distances.get(vertex) + 1);
                    queue.add(neighbor);
                }
            }
        }
        return -1;
    }

    public void pathsOfLengthN(T startVertex, int goalLength) {
        Set<T> visited = new HashSet<>();
        ArrayList<T> startPath = new ArrayList<>();
        startPath.add(startVertex);
        pathsOfLengthNUtil(startVertex, goalLength, visited, startPath);
    }

    private void pathsOfLengthNUtil(T vertex, int goalLength, Set<T> visited, List<T> currentPath) {
        if (currentPath.size()==goalLength+1) {
            System.out.println(currentPath);
            return;
        }
        visited.add(vertex);
        for (T neighbor : getNeighbors(vertex)) {
            if (!visited.contains(neighbor)) {
                currentPath.add(neighbor);
                pathsOfLengthNUtil(neighbor, goalLength, visited, currentPath);
                currentPath.remove(neighbor);
            }
        }
        visited.remove(vertex);
    }


    public void findPath(T startVertex, T endVertex) {
        Set<T> visited = new HashSet<>();
        java.util.Stack<T> invertedPath = new java.util.Stack<>();
        visited.add(startVertex);
        invertedPath.push(startVertex);

        while(!invertedPath.isEmpty() && !invertedPath.peek().equals(endVertex)) {
            T currentVertex = invertedPath.peek();
            T tmp = currentVertex;

            for(T vertex : getNeighbors(currentVertex)) {
                tmp = vertex;
                if(!visited.contains(vertex)) {
                    break;
                }
            }

            if(!visited.contains(tmp)) {
                visited.add(tmp);
                invertedPath.push(tmp);
            }
            else {
                invertedPath.pop();
            }
        }

        Stack<T> path = new java.util.Stack<>();
        while(!invertedPath.isEmpty()) {
            path.push(invertedPath.pop());
        }
        while(!path.isEmpty()) {
            System.out.println(path.pop());
        }
    }

    @Override
    public String toString() {
        String ret = new String();
        for (Entry<T, Set<T>> vertex : adjacencyList.entrySet())
            ret += vertex.getKey() + ": " + vertex.getValue() + "\n";
        return ret;
    }



}

public class PoplaveniGradovi {

    public static void dfs(AdjacencyListGraph<String> graph, String vertex, HashSet<String> visited) {
        visited.add(vertex);
        for (String neighbor : graph.getNeighbors(vertex)) {
            if (!visited.contains(neighbor)) {
                dfs(graph, neighbor, visited);
            }
        }
    }

    public static int grCities(AdjacencyListGraph<String> graph) {
        HashSet<String> visited = new HashSet<>();
        int groups = 0;
        for(String vertex : graph.getAdjacencyList().keySet()) {
            if(!visited.contains(vertex)) {

                dfs(graph, vertex, visited);
                groups++;
            }
        }
        return groups;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n = input.nextInt();
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        for (int i = 0; i < n; i++) {
            String vertex = input.next();
            String vertex2 = input.next();
            graph.addVertex(vertex);
            graph.addVertex(vertex2);
            graph.addEdge(vertex, vertex2);
        }
        int k = input.nextInt();
        for (int i = 0; i < k; i++) {
            String vertex = input.next();
            String vertex2 = input.next();
            graph.removeEdge(vertex, vertex2);
        }

        System.out.println(grCities(graph));
    }

}
