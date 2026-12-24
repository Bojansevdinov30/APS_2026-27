package dadeniVezbi.courses2026_27.Graphs.IngredientsTransformation;
/*You're given recipe ingredients, where some needed ingredients aren't available. It's possible to transform the available ingredients into the ones needed for the recipe and each transformation has a price. You're given the possible direct transformations and the price of each transformation. Determine the minimum price to transform the available ingredients into the needed ingredients.



Input: The first line contains the number of ingredients in each set (available/needed) N. The next N lines contain the pairs of ingredients: available ingredient and the ingredient it needs to be transformed into. The next line contains the number of possible transformations M, followed by M lines that contain the transformations and their prices.

Output: The minimum cost to transform all ingredients.

Example:

Input:

4
Flour Flour
Pork Bacon
Bacon Pork
Chicken Ham
6
Flour Pork 2
Pork Bacon 5
Bacon Pork 5
Bacon Ham 1
Ham Pork 2
Chicken Ham 20

Output: 28

(Explanation:

transformation flour->flour 0

transformation pork->bacon 5

transformation bacon->pork 3

transformation chicken->ham 20

total: 28

)

For example:

Input	Result
4
Flour Flour
Pork Bacon
Bacon Pork
Chicken Ham
6
Flour Pork 2
Pork Bacon 5
Bacon Pork 5
Bacon Ham 1
Ham Pork 2
Chicken Ham 20
28
3
Flour Dough
Milk Cheese
Sugar Syrup
6
Flour Dough 3
Dough Bread 6
Milk Cheese 8
Sugar Syrup 9
Sugar Honey 4
Honey Syrup 2
17*/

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
        // adjacencyList.get(destination).put(source, weight);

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

    public void DFSnonR(T startVertex) {

        Set<T> visited = new HashSet<>();

        Stack<T> stack = new Stack<>();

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


    // =========================================================
    // BFS
    // =========================================================

    public void BFS(T startVertex) {

        Set<T> visited = new HashSet<>();

        Queue<T> queue = new ArrayDeque<>();

        visited.add(startVertex);

        queue.offer(startVertex);

        while (!queue.isEmpty()) {

            T vertex = queue.poll();

            System.out.print(vertex + " ");

            for (T neighbor : getNeighbors(vertex)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);

                    queue.offer(neighbor);
                }
            }
        }
    }


    // =========================================================
    // BIDIRECTIONAL SEARCH
    // =========================================================

    public boolean bidirectionalSearch(T startVertex, T endVertex) {

        if (startVertex.equals(endVertex)) {
            return true;
        }

        Set<T> visitedFromStart = new HashSet<>();
        Set<T> visitedFromEnd = new HashSet<>();

        Queue<T> queueFromStart = new ArrayDeque<>();
        Queue<T> queueFromEnd = new ArrayDeque<>();


        visitedFromStart.add(startVertex);
        queueFromStart.offer(startVertex);

        visitedFromEnd.add(endVertex);
        queueFromEnd.offer(endVertex);


        while (!queueFromStart.isEmpty()
                && !queueFromEnd.isEmpty()) {

            if (pathExists(
                    queueFromStart,
                    visitedFromStart,
                    visitedFromEnd)) {

                return true;
            }

            if (pathExists(
                    queueFromEnd,
                    visitedFromEnd,
                    visitedFromStart)) {

                return true;
            }
        }

        return false;
    }


    private boolean pathExists(
            Queue<T> queue,
            Set<T> visitedFromThisEnd,
            Set<T> visitedFromOtherEnd) {

        T currentVertex = queue.poll();

        for (T neighbor : getNeighbors(currentVertex)) {

            if (visitedFromOtherEnd.contains(neighbor)) {
                return true;
            }

            if (!visitedFromThisEnd.contains(neighbor)) {

                visitedFromThisEnd.add(neighbor);

                queue.offer(neighbor);
            }
        }

        return false;
    }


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

}

public class IngredientsTransformation {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<String, String> transformations = new HashMap<>();


        for (int i = 0; i < n; i++) {
            String material1 = sc.next();
            String material2 = sc.next();

            transformations.put(material1, material2);
        }
        AdjacencyListGraph<String> graph = new AdjacencyListGraph<>();
        int m = sc.nextInt();
        for (int i = 0; i < m; i++) {
            String material1 = sc.next();
            String material2 = sc.next();
            int weight = sc.nextInt();
            graph.addVertex(material1);
            graph.addVertex(material2);
            graph.addEdge(material1, material2, weight);
        }
        int sum = 0;
        for (String from:  transformations.keySet()) {
            sum += graph.shortestPath(from).get(transformations.get(from));
        }
        System.out.println(sum);


    }

}
