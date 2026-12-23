package labs.Lab9.MyLab3;
/*You are given a network of routers labeled with numbers from 0 to N-1 connected by M undirected links. Packets broadcast from a router have a time-to-live (TTL) of K hops and can reach any other router within a distance of up to K hops.

Find the router that reaches the greatest number of other routers. If multiple routers tie for the maximum reach, break ties lexicographically (smallest label).

Input: The first line contains the number of nodes N. The next line contains the number of links M. The next M lines each contain a pair of integers representing a link between them. The last line contains the hop limit K.


Output: the router than can reach the greatest number of other routers

Example:

Input:

5
4
0 1
1 2
1 3
3 4
1


Output: 1

For example:

Input	Result
5
4
0 1
1 2
1 3
3 4
1
1
5
5
0 1
1 2
2 3
3 0
0 4
2
0
*/

import java.util.*;

class AdjacencyListGraph<T> {

    /*
     * vertex -> (neighbor -> weight)
     *
     * Example:
     *
     * A -> {B=5, C=2}
     *
     * means:
     * A --5-- B
     * A --2-- C
     */
    private Map<T, Map<T, Integer>> adjacencyList;

    public Map<T, Map<T, Integer>> getAdjacencyList() {
        return adjacencyList;
    }

    public void setAdjacencyList(Map<T, Map<T, Integer>> adjacencyList) {
        this.adjacencyList = adjacencyList;
    }

    public AdjacencyListGraph() {
        adjacencyList = new HashMap<>();
    }


    // =========================================================
    // ADD VERTEX
    // =========================================================

    public void addVertex(T vertex) {

        if (!adjacencyList.containsKey(vertex)) {
            adjacencyList.put(vertex, new HashMap<>());
        }
    }


    // =========================================================
    // REMOVE VERTEX
    // =========================================================

    public void removeVertex(T vertex) {

        // Remove vertex from all neighbor maps
        for (Map<T, Integer> neighbors : adjacencyList.values()) {
            neighbors.remove(vertex);
        }

        // Remove the vertex itself
        adjacencyList.remove(vertex);
    }


    // =========================================================
    // ADD EDGE
    // =========================================================

    // Weighted edge
    public void addEdge(T source, T destination, int weight) {

        addVertex(source);
        addVertex(destination);

        adjacencyList.get(source).put(destination, weight);

        // UNDIRECTED GRAPH
        adjacencyList.get(destination).put(source, weight);

        /*
         * DIRECTED GRAPH:
         *
         * remove/comment:
         *
         * adjacencyList.get(destination).put(source, weight);
         */
    }


    // Optional:
    // If no weight is given, assume weight = 1
    public void addEdge(T source, T destination) {
        addEdge(source, destination, 1);
    }


    // =========================================================
    // REMOVE EDGE
    // =========================================================

    public void removeEdge(T source, T destination) {

        if (adjacencyList.containsKey(source)) {
            adjacencyList.get(source).remove(destination);
        }

        // UNDIRECTED GRAPH
        if (adjacencyList.containsKey(destination)) {
            adjacencyList.get(destination).remove(source);
        }

        /*
         * DIRECTED GRAPH:
         *
         * remove/comment the second part.
         */
    }


    // =========================================================
    // GET NEIGHBORS
    // =========================================================

    public Set<T> getNeighbors(T vertex) {

        if (!adjacencyList.containsKey(vertex)) {
            return new HashSet<>();
        }

        return adjacencyList.get(vertex).keySet();
    }


    // =========================================================
    // GET WEIGHT
    // =========================================================

    public Integer getWeight(T source, T destination) {

        if (!adjacencyList.containsKey(source)) {
            return null;
        }

        return adjacencyList.get(source).get(destination);
    }


    // =========================================================
    // DFS - RECURSIVE
    // =========================================================

    public void DFS(T startVertex) {

        Set<T> visited = new HashSet<>();

        DFSUtil(startVertex, visited);
    }


    private void DFSUtil(T vertex, Set<T> visited) {

        visited.add(vertex);

        System.out.print(vertex + " ");

        for (T neighbor : getNeighbors(vertex)) {

            if (!visited.contains(neighbor)) {
                DFSUtil(neighbor, visited);
            }
        }
    }


    // =========================================================
    // DFS - ITERATIVE
    // =========================================================



    // =========================================================
    // BFS
    // ========================================================


    // =========================================================
    // BIDIRECTIONAL SEARCH
    // =========================================================



    // =========================================================
    // TOPOLOGICAL SORT
    // =========================================================

    private void topologicalSortUtil(
            T vertex,
            Set<T> visited,
            Stack<T> stack) {

        visited.add(vertex);

        for (T neighbor : getNeighbors(vertex)) {

            if (!visited.contains(neighbor)) {

                topologicalSortUtil(
                        neighbor,
                        visited,
                        stack
                );
            }
        }

        // Push AFTER visiting all descendants
        stack.push(vertex);
    }


    public List<T> topologicalSort() {

        java.util.Stack<T> stack = new java.util.Stack<>();

        Set<T> visited = new HashSet<>();


        for (T vertex : adjacencyList.keySet()) {

            if (!visited.contains(vertex)) {

                topologicalSortUtil(
                        vertex,
                        visited,
                        stack
                );
            }
        }


        List<T> result = new ArrayList<>();

        while (!stack.isEmpty()) {
            result.add(stack.pop());
        }

        return result;
    }


    // =========================================================
    // DIJKSTRA
    // =========================================================

    /*
     * Helper class used by the PriorityQueue.
     *
     * We store:
     *
     * vertex
     * distance from start
     */
    private static class NodeDistance<U> {

        U vertex;
        int distance;

        public NodeDistance(U vertex, int distance) {
            this.vertex = vertex;
            this.distance = distance;
        }
    }


    public Map<T, Integer> shortestPath(T startVertex) {

        // vertex -> shortest known distance from start
        Map<T, Integer> distances = new HashMap<>();


        // Initially all distances are infinity
        for (T vertex : adjacencyList.keySet()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }


        // Start vertex has distance 0
        distances.put(startVertex, 0);


        // Smallest distance comes out first
        PriorityQueue<NodeDistance<T>> queue = new PriorityQueue<>(
                Comparator.comparingInt(node -> node.distance));


        queue.add(new NodeDistance<>(startVertex, 0));


        while (!queue.isEmpty()) {
            NodeDistance<T> currentEntry = queue.poll();
            T current = currentEntry.vertex;
            int currentDistance = currentEntry.distance;

            /*
             * We may have an old entry in the queue.
             *
             * Example:
             *
             * A initially found with distance 10
             * later found with distance 5
             *
             * Queue may contain:
             *
             * (A,5)
             * (A,10)
             *
             * When (A,10) eventually comes out,
             * we simply ignore it.
             */
            if (currentDistance != distances.get(current)) {
                continue;
            }

            /*
             * adjacencyList.get(current) is:
             *
             * Map<T,Integer>
             *
             * so entrySet() gives:
             *
             * neighbor -> weight
             */
            for (Map.Entry<T, Integer> neighborEntry : adjacencyList.get(current).entrySet()) {

                T neighbor = neighborEntry.getKey();
                int weight = neighborEntry.getValue();
                int newDistance = currentDistance + weight;

                /*
                 * RELAXATION
                 *
                 * Is going:
                 *
                 * start -> ... -> current -> neighbor
                 *
                 * shorter than the best known path
                 * to neighbor?
                 */
                if (newDistance < distances.get(neighbor)) {
                    distances.put(neighbor, newDistance);
                    queue.add(new NodeDistance<>(neighbor, newDistance));
                }
            }
        }


        return distances;
    }

    public void findPath(T startVertex, T endVertex) {
        Set<T> visited = new HashSet<>();
        Stack<T> invertedPath = new Stack<>();
        visited.add(startVertex);
        invertedPath.push(startVertex);

        while (!invertedPath.isEmpty() && !invertedPath.peek().equals(endVertex)) {
            T currentVertex = invertedPath.peek();
            T tmp = currentVertex;

            for (T vertex : getNeighbors(currentVertex)) {
                tmp = vertex;
                if (!visited.contains(vertex)) {
                    break;
                }
            }

            if (!visited.contains(tmp)) {
                visited.add(tmp);
                invertedPath.push(tmp);
            } else {
                invertedPath.pop();
            }
        }

        Stack<T> path = new Stack<>();

        while (!invertedPath.isEmpty()) {
            path.push(invertedPath.pop());
        }

        while (!path.isEmpty()) {
            System.out.println(path.pop());
        }
    }

    public void topologicalSortBook() {
        Set<T> visited = new HashSet<>();

        Stack<T> s = new Stack<>();

        for (T vertex : adjacencyList.keySet()) {
            dfsVisit(vertex, visited, s);
        }

        while (!s.isEmpty()) {
            System.out.println(s.pop());
        }
    }

    private void dfsVisit(T vertex, Set<T> visited, Stack<T> s) {
        if (!visited.contains(vertex)) {
            visited.add(vertex);
            for (T v : getNeighbors(vertex)) {
                dfsVisit(v, visited, s);
            }
            s.push(vertex);
        }
    }

    public int findConnectedCities() {
        Set<T> visited = new HashSet<>();
        int count = 0;

        for (T teme : adjacencyList.keySet()) {
            if (!visited.contains(teme)) {
                DFSUtil(teme, visited);
                count++;
            }
        }

        return count;
    }

    public int findGroups() {
        Set<T> set = new HashSet<>();
        int count = 0;
        for(T vertex : adjacencyList.keySet()) {
            if(!set.contains(vertex)) {
                count++;
                DFSUtil(vertex, set);
            }
        }
        return count;
    }

    public int BFS(T startVertex, int tll) {
        Set<T> visited = new HashSet<>();
        Queue<T> queue = new LinkedList<>();
        int counter = 0;
        visited.add(startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty() && tll > 0) {
            T vertex = queue.poll();
            // System.out.print(vertex + " ");

            for (T neighbor : getNeighbors(vertex)) {
                if (!visited.contains(neighbor)) {
                    counter++;
                    visited.add(neighbor);
                    queue.add(neighbor);
                }
            }
            tll--;
        }
        return counter;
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

    public int shortestPath(T startVertex, int tll) {
        Map<T, Integer> distances = new HashMap<T, Integer>();
        Queue<T> queue = new LinkedList<T>();
        int counter =0;
        distances.put(startVertex,0);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            T vertex = queue.poll();

            for (T neighbor : getNeighbors(vertex)) {
                if (!distances.containsKey(neighbor)) {
                    distances.put(neighbor, distances.get(vertex) + 1);
                    queue.add(neighbor);
                }
            }
        }
        for(T key: distances.keySet()){
            if(distances.get(key) <= tll){
                counter++;
            }
        }
        return counter;
    }




}
public class MyLab3 {
//
//    private static int dfs(
//            AdjacencyListGraph<Integer> graph,
//            int current,
//            int TTL,
//            Set<Integer> visited) {
//
//        visited.add(current);
//
//        int count = 1;
//
//        for (int neighbor : graph.getNeighbors(current)) {
//
//            if (!visited.contains(neighbor) && ) {
//
//                count += dfs(graph, neighbor, visited);
//            }
//        }
//
//        return count;
//    }


//    public static int countTTL(
//            AdjacencyListGraph<Integer> graph,
//            int n,
//            int k) {
//
//        Set<Integer> visited = new HashSet<>();
//
//        int max = 0;
//
//        for (int i = 0; i < n; i++) {
//
//            if (!visited.contains(i)) {
//
//                int size = dfs(graph, i, k, visited);
//
//                if (size < k && size >= 2) {
//                    max = Math.max(max, size);
//                }
//            }
//        }
//
//        return max;
//    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        AdjacencyListGraph<Integer> graph = new AdjacencyListGraph<>();

        for (int i = 0; i < n; i++) {
            graph.addVertex(i);
        }

        for (int i = 0; i < m; i++) {

            int a = sc.nextInt();
            int b = sc.nextInt();

            graph.addEdge(a, b);
        }

        int k = sc.nextInt();

        int tll = -1;
        int index = -1;
        for (int i = 0; i < n; i++) {
            int current = graph.shortestPath(i, k);
            if(current > tll){
                tll = current;
                index = i;
            }else if(current == tll){
                if(i < index){
                    index = i;
                }
            }
        }
        System.out.println(index);
    }
}
