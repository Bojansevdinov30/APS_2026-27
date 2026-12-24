package dadeniVezbi.courses2026_27.Graphs.NeighborhoodConnection;
/*A newly established city needs to connect its neighborhoods with roads. The mayor wants to ensure that every neighborhood is accessible from any other neighborhood while minimizing the cost of building the roads. A list of possible roads and the cost of building each road is given. Determine the minimum cost to connect all neighborhoods.



Input: The first line contains the number of neighborhoods N. The next N lines contain the names of the neighborhoods. The next line contains the number of possible roads M, followed by M lines that contain the two neighborhoods connected by each road and the cost of building that road.

Output: The minimum cost to connect all neighborhoods.

Example:

Input:

4
Downtown
Uptown
Riverview
Lakeside
5
Downtown Uptown 400
Downtown Riverview 200
Uptown Riverview 100
Riverview Lakeside 500
Uptown Lakeside 300

Output: 600 (Explanation: the roads Downtown-Riverview, Uptown-Riverview and Uptown-Lakeside will be built)


For example:

Input	Result
4
Downtown
Uptown
Riverview
Lakeside
5
Downtown Uptown 400
Downtown Riverview 200
Uptown Riverview 100
Riverview Lakeside 500
Uptown Lakeside 300
600
3
Downtown
Uptown
Riverview
3
Downtown Uptown 100
Uptown Riverview 200
Downtown Riverview 120
220
*/

import java.util.*;


class Edge {
    private int fromVertex, toVertex;
    private int weight;

    public Edge(int fromVertex, int toVertex, int weight) {
        this.fromVertex = fromVertex;
        this.toVertex = toVertex;
        this.weight = weight;
    }

    public int getFromVertex() {
        return fromVertex;
    }

    public int getToVertex() {
        return toVertex;
    }

    public int getWeight() {
        return weight;
    }

    public void setFromVertex(int fromVertex) {
        this.fromVertex = fromVertex;
    }

    public void setToVertex(int toVertex) {
        this.toVertex = toVertex;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

}


class AdjacencyMatrixGraph<T> {
    private int numVertices;
    private int[][] matrix;
    private T[] vertices;

    @SuppressWarnings("unchecked")
    public AdjacencyMatrixGraph(int numVertices) {
        this.numVertices = numVertices;
        matrix = new int[numVertices][numVertices];
        vertices = (T[]) new Object[numVertices];
    }

    public void addVertex(int index, T data) {
        vertices[index] = data;
    }

    public T getVertex(int index) {
        return vertices[index];
    }

    public void addEdge(int source, int destination, int weight) {
        matrix[source][destination] = weight;
        // matrix[destination][source] = weight; // For undirected graph
    }

    public void addEdge(int source, int destination) {
        matrix[source][destination] = 1;
        matrix[destination][source] = 1; // For undirected graph
    }

    public boolean isEdge(int source, int destination) {
        return matrix[source][destination] != 0;
    }

    public void removeEdge(int source, int destination) {
        matrix[source][destination] = 0;
        matrix[destination][source] = 0; // For undirected graph
    }

    @SuppressWarnings("unchecked")
    public void removeVertex(int vertexIndex) {

        if (vertexIndex < 0 || vertexIndex >= numVertices) {
            throw new IndexOutOfBoundsException("Vertex index out of bounds!");
        }

        int[][] newMatrix = new int[numVertices - 1][numVertices - 1];
        T[] newVertices = (T[]) new Object[numVertices - 1];

        // Copy the vertices and matrix excluding the given vertex
        int ni = 0;
        for (int i = 0; i < numVertices; i++) {
            if (i == vertexIndex) continue;

            int nj = 0;
            for (int j = 0; j < numVertices; j++) {
                if (j == vertexIndex) continue;

                newMatrix[ni][nj] = matrix[i][j];
                nj++;
            }

            newVertices[ni] = vertices[i];
            ni++;
        }

        // Replace the old matrix and vertices with the new ones
        matrix = newMatrix;
        vertices = newVertices;
        numVertices--;
    }

    // Function to get all neighbors of a vertex


    public List<T> getNeighbors(int vertexIndex) {
        List<T> neighbors = new ArrayList<>();
        for (int i = 0; i < matrix[vertexIndex].length; i++) {
            if (matrix[vertexIndex][i] == 1) {
                neighbors.add(vertices[i]);

            }

        }
        return neighbors;

    }

    //Kruskal Algorithm
    private List<Edge> getAllEdges() {
        List<Edge> edges = new ArrayList<>();

        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                if (isEdge(i, j)) {
                    edges.add(new Edge(i, j, matrix[i][j]));
                }
            }
        }
        return edges;
    }

    public void union(int u, int v, int[] trees) {
        int findWhat, replaceWith;
        if (u < v) {
            findWhat = trees[v];
            replaceWith = trees[u];
        } else {
            findWhat = trees[u];
            replaceWith = trees[v];
        }
        for (int i = 0; i < trees.length; i++) {
            if (trees[i] == findWhat) {
                trees[i] = replaceWith;
            }
        }
    }

    public List<Edge> kruskal() {
        List<Edge> mstEdges = new ArrayList<>();
        List<Edge> allEdges = getAllEdges();
        allEdges.sort(Comparator.comparingInt(Edge::getWeight));

        int[] trees = new int[numVertices];

        for (int i = 0; i < numVertices; i++) {
            trees[i] = i;
        }

        for (Edge e : allEdges) {
            if (trees[e.getFromVertex()] != trees[e.getToVertex()]) {
                mstEdges.add(e);

                union(e.getFromVertex(), e.getToVertex(), trees);
            }
        }

        return mstEdges;

    }

    //Prim Algorithm
    public List<Edge> prim(int startVertexIndex) {
        List<Edge> mstEdges = new ArrayList<>();
        Queue<Edge> q = new PriorityQueue<>(Comparator.comparingInt(Edge::getWeight));

        boolean[] included = new boolean[numVertices];

        for (int i = 0; i < numVertices; i++) {
            included[i] = false;
        }

        included[startVertexIndex] = true;

        for (int i = 0; i < numVertices; i++) {
            if (isEdge(startVertexIndex, i)) {
                q.add(new Edge(startVertexIndex, i, matrix[startVertexIndex][i]));
            }
        }

        while (!q.isEmpty()) {
            Edge e = q.poll();

            if (!included[e.getToVertex()]) {
                included[e.getToVertex()] = true;
                mstEdges.add(e);
                for (int i = 0; i < numVertices; i++) {
                    if (!included[i] && isEdge(e.getToVertex(), i)) {
                        q.add(new Edge(e.getToVertex(), i, matrix[e.getToVertex()][i]));
                    }
                }
            }
        }

        return mstEdges;
    }

    public List<Edge> adaptedKruskal(int[] trees) {
        List<Edge> mstEdges = new ArrayList<>();
        List<Edge> allEdges = getAllEdges();

        allEdges.sort(Comparator.comparingInt(Edge::getWeight));
        for (Edge e : allEdges) {
            if (trees[e.getFromVertex()] != trees[e.getToVertex()]) {
                mstEdges.add(e);

                union(e.getFromVertex(), e.getToVertex(), trees);
            }
        }
        return mstEdges;
    }

    //raboti so negativni tezini, ama ne i so negativni ciklusi
    public int[][] floydWarshall() {
        int[][] dist = new int[numVertices][numVertices];
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                if (i == j) {
                    dist[i][j] = 0;
                } else if (matrix[i][j] != 0) {
                    dist[i][j] = matrix[i][j];
                } else {
                    dist[i][j] = Integer.MAX_VALUE;
                }
            }
        }

        for (int k = 0; k < numVertices; k++) {
            for (int i = 0; i < numVertices; i++) {
                for (int j = 0; j < numVertices; j++) {
                    if (dist[i][k] != Integer.MAX_VALUE &&
                            dist[k][j] != Integer.MAX_VALUE &&
                            dist[i][k] + dist[k][j] < dist[i][j]) {

                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        return dist;
    }

    public void printMatrix() {
        for (int i = 0; i < numVertices; i++) {
            for (int j = 0; j < numVertices; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }

    public int shortestPathsFrom(int vertexIndex, int to) {
        boolean[] visited = new boolean[numVertices];
        int[] distances = new int[numVertices];
        for (int i = 0; i < numVertices; i++) {
            visited[i] = false;
            distances[i] = -1;
        }
        visited[vertexIndex] = true;
        distances[vertexIndex] = 0;
        System.out.println(vertexIndex + ": " + vertices[vertexIndex]);

        Queue<Integer> q = new ArrayDeque<>();
        q.offer(vertexIndex);

        int tmp;

        while (!q.isEmpty()) {
            tmp = q.poll();
            for (int i = 0; i < numVertices; i++) {
                if (isEdge(tmp, i)) {
                    if (!visited[i]) {
                        visited[i] = true;
                        distances[i] = distances[tmp] + 1;
                        System.out.println(i + ": " + vertices[i]);
                        q.offer(i);
                    }
                }
            }
        }
        return distances[to];
    }

}


public class NeighborhoodConnection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numVertices = sc.nextInt();
        AdjacencyMatrixGraph<String> graph = new AdjacencyMatrixGraph<>(numVertices);
        HashMap<String, Integer> neighborhoodToIndex = new HashMap<>();
        for (int i = 0; i < numVertices; i++) {
            String neighborhood = sc.next();
            neighborhoodToIndex.put(neighborhood, i);
            graph.addVertex(i, neighborhood);
        }
        int m = sc.nextInt();
        for (int i = 0; i < m; i++) {
            graph.addEdge(neighborhoodToIndex.get(sc.next()), neighborhoodToIndex.get(sc.next()), sc.nextInt());
        }

        List<Edge> k = graph.kruskal();
        int sum = 0;
        for (Edge e : k) {
            sum += e.getWeight();
        }
        System.out.println(sum);

    }

}

