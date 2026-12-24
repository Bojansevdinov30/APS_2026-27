
package dadeniVezbi.courses2026_27.Graphs.Modules;
// TODO: !!!
/*You're given a software project that consists of multiple modules. Each module takes a certain amount of time to compile, and modules can be dependent on each other (can't start compiling module 2 before module 1 is compiled). Determine the minimum time to compilethe entire project if it's possible to compile independent modules in parallel.



Input: The first line contains the number of modules N. The next N lines contain the names of the modules and the time needed for each module. The next line contains the number of dependencies M, followed by M lines that contain the dependencies. (Module2 Module1 means that Module2 depends on Module1)

Output: The minimum time to compile the project.

Example:

Input:

5
Module1 3
Module2 5
Module3 2
Module4 7
Module5 4
2
Module2 Module1
Module4 Module3

Output: 9

(Explanation: modules 1, 3 and 5 can be compiled in parallel. After module 1 is done, module 2 can be compiled, and the minimum time needed for it will be (5+3) 8. Module 4 can start after module 3 and needs a minimum time of (2 + 7) 9. Because modules 1 and 2 and modules 3 and 4 can be compiled in parallel, and module 5 can also be compiled in parallel, the minimum time to compile the entire project is 9.)


For example:

Input	Result
5
Module1 3
Module2 5
Module3 2
Module4 7
Module5 4
2
Module2 Module1
Module4 Module3
9
5
ModuleA 3
ModuleB 2
ModuleC 4
ModuleD 5
ModuleE 1
4
ModuleC ModuleA
ModuleC ModuleB
ModuleD ModuleC
ModuleE ModuleB
12
*/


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
        // adjacencyList.get(destination).add(source); // for undirected graph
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

    @SuppressWarnings("unchecked")
    public int shortestPath(Integer startVertex) {
        Map<Integer, Integer> distances = new HashMap<>();
        Queue<Integer> queue = new LinkedList<>();

        distances.put(startVertex, startVertex);
        queue.add(startVertex);

        while (!queue.isEmpty()) {
            Integer vertex = queue.poll();
            for (T neighbor : getNeighbors((T) vertex)) {
                if (!distances.containsKey(neighbor)) {
                    distances.put((Integer) neighbor, distances.get(vertex) + vertex);
                    queue.add((Integer) neighbor);
                }
            }
        }
        int max = -1;
        for (Integer vertex : distances.keySet()) {
            if(distances.get(vertex) > max){
                max = distances.get(vertex);
            }
        }
        return max;
    }

    public void pathsOfLengthN(T startVertex, int goalLength) {
        Set<T> visited = new HashSet<>();
        ArrayList<T> startPath = new ArrayList<>();
        startPath.add(startVertex);
        pathsOfLengthNUtil(startVertex, goalLength, visited, startPath);
    }

    private void pathsOfLengthNUtil(T vertex, int goalLength, Set<T> visited, List<T> currentPath) {
        if (currentPath.size() == goalLength + 1) {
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

        Stack<T> path = new java.util.Stack<>();
        while (!invertedPath.isEmpty()) {
            path.push(invertedPath.pop());
        }
        while (!path.isEmpty()) {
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



}


public class Modules {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        AdjacencyListGraph<String> graph =
                new AdjacencyListGraph<>();

        Map<String, Integer> duration = new HashMap<>();

        // 1. Read modules and their durations
        for (int i = 0; i < n; i++) {

            String module = sc.next();
            int days = sc.nextInt();

            graph.addVertex(module);
            duration.put(module, days);
        }

        // 2. Read dependencies
        int m = sc.nextInt();

        for (int i = 0; i < m; i++) {

            String module2 = sc.next();
            String module1 = sc.next();

            // module2 depends on module1
            // Therefore: module1 -> module2
            graph.addEdge(module1, module2);
        }

        // 3. Get topological ordering
        List<String> order = graph.topologicalSort();

        // 4. Initialize DP
        Map<String, Integer> dp = new HashMap<>();

        for (String module : duration.keySet()) {
            dp.put(module, duration.get(module));
        }

        // 5. Calculate earliest finishing times
        for (String current : order) {

            for (String neighbor : graph.getNeighbors(current)) {

                int newTime = dp.get(current)
                        + duration.get(neighbor);

                dp.put(neighbor,
                        Math.max(dp.get(neighbor), newTime));
            }
        }

        // 6. Find the maximum finishing time
        int answer = 0;

        for (String module : dp.keySet()) {
            answer = Math.max(answer, dp.get(module));
        }

        System.out.println(answer);

        sc.close();
    }
}

