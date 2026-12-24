package dadeniVezbi.courses2026_27.Graphs.Tasks;
// TODO: !!!
/*You're given a project that consists of multiple tasks. Each task takes a certain amount of days to complete, and tasks can be dependent on each other (can't start task 2 before task 1 is completed). Determine the minimum number of days to complete the entire project if it's possible to work on independent tasks in parallel.



Input: The first line contains the number of tasks N. The next N lines contain the names of the tasks and the time needed for each task. The next line contains the number of dependencies M, followed by M lines that contain the dependencies. (Task2 Task1 means that Task2 depends on Task1)

Output: The minimum number of days to complete the project.

Example:

Input:

5
Task1 3
Task2 5
Task3 2
Task4 7
Task5 4
2
Task2 Task1
Task4 Task3

Output: 9

(Explanation: tasks 1, 3 and 5 can be done in parallel. After task 1 is done, task 2 can be started, and will need at least (5+3) 8 days. Task 4 can start after task 3 and needs at least (2 + 7) 9 days. Because tasks 1 and 2 and tasks 3 and 4 can be done in parallel, and task 5 can also be done in parallel, it takes 9 days to complete the entire project.)


For example:

Input	Result
5
Task1 3
Task2 5
Task3 2
Task4 7
Task5 4
2
Task2 Task1
Task4 Task3
9
5
TaskA 3
TaskB 2
TaskC 4
TaskD 5
TaskE 1
4
TaskC TaskA
TaskC TaskB
TaskD TaskC
TaskE TaskB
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


public class Tasks {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        AdjacencyListGraph<String> graph =
                new AdjacencyListGraph<>();

        Map<String, Integer> duration = new HashMap<>();

        // 1. Read tasks and their durations
        for (int i = 0; i < n; i++) {

            String task = sc.next();
            int days = sc.nextInt();

            graph.addVertex(task);
            duration.put(task, days);
        }

        // 2. Read dependencies
        int m = sc.nextInt();

        for (int i = 0; i < m; i++) {

            String task2 = sc.next();
            String task1 = sc.next();

            // Task2 depends on Task1
            // Therefore: Task1 -> Task2
            graph.addEdge(task1, task2);
        }

        // 3. Get topological ordering
        List<String> order = graph.topologicalSort();

        // 4. Initialize DP
        Map<String, Integer> dp = new HashMap<>();

        for (String task : duration.keySet()) {
            dp.put(task, duration.get(task));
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

        for (String task : dp.keySet()) {
            answer = Math.max(answer, dp.get(task));
        }

        System.out.println(answer);

        sc.close();
    }
}

