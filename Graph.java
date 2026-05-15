/*
 * Bhuwan Bhandari 
 * This defines the graph that is used to play the game
 * also includes all the graph and the structure that setts up the game so we can play it in real life
 * Voronoi Game
 * 
 */
// import java.util.*;
// import java.io.*;

// public class Graph {
//     private List<Vertex> vertices;  
//     private Map<Vertex, List<Edge>> adjacencyList;  
//     private int vertexCount;

//     // Default constructor
//     public Graph() {
//         this(0);
//     }

//     public Graph(String filename) {
//         vertices = new ArrayList<>();  
//         adjacencyList = new HashMap<>();
//         vertexCount = 0;

//         try {
//             // Setup for reading the file
//             FileReader fr = new FileReader(filename);
//             BufferedReader br = new BufferedReader(fr);

//             // Get the number of vertices from the file and initialize that number of vertices
//             Integer numVertices = Integer.valueOf(br.readLine().split(": ")[1]);
//             for (int i = 0; i < numVertices; i++) {
//                 addVertex();  // Add vertices dynamically
//             }

//             // Read in the edges specified by the file and create them
//             String header = br.readLine();  // Skip the header
//             String line = br.readLine();  // Start reading edges
//             while (line != null) {
//                 String[] arr = line.split(",");
//                 Integer start = Integer.valueOf(arr[0]);
//                 Integer end = Integer.valueOf(arr[1]);

//                 // Create the edge with weight 1
//                 Edge edge = new Edge(vertices.get(start), vertices.get(end), 1.0);

//                 // Add the edge to the adjacency list of both vertices
//                 addEdge(vertices.get(start), vertices.get(end), 1.0);

//                 // Read the next line
//                 line = br.readLine();
//             }

//             // Close the reader
//             br.close();
//             System.out.println("Edges: " + getEdges());

//         } catch (FileNotFoundException ex) {
//             System.out.println("Graph constructor:: unable to open file " + filename + ": file not found");
//         } catch (IOException ex) {
//             System.out.println("Graph constructor:: error reading file " + filename);
//         }
//     }

//     // Constructor to create a graph with 'n' vertices and specified probability for edges
//     public Graph(int n) {
//         this(n, 0.0);
//     }

//     // Constructor to create a graph with 'n' vertices and probability for edges
//     public Graph(int n, double probability) {
//         if (n < 0 || probability < 0 || probability > 1) {
//             throw new IllegalArgumentException("Number of vertices must be non-negative, and probability must be between 0 and 1.");
//         }

//         vertices = new ArrayList<>();
//         adjacencyList = new HashMap<>();
//         vertexCount = 0;

//         for (int i = 0; i < n; i++) {
//             addVertex();
//         }

//         // Add edges with the given probability
//         Random random = new Random();
//         for (int i = 0; i < n; i++) {
//             for (int j = i + 1; j < n; j++) {
//                 if (random.nextDouble() < probability) {
//                     addEdge(vertices.get(i), vertices.get(j), 1.0);
//                 }
//             }
//         }
//     }

//     public int size() {
//         return vertexCount;
//     }

//     public Iterable<Vertex> getVertices() {
//         return vertices; 
//     }

//     // Returns an Iterable object that iterates over the edges.
//     public Iterable<Edge> getEdges() {
//         Set<Edge> edgeSet = new HashSet<>();
//         for (List<Edge> edges : adjacencyList.values()) {
//             edgeSet.addAll(edges);
//         }
//         return edgeSet;
//     }

//     // Adds a vertex and returns it
//     public Vertex addVertex() {
//         Vertex newVertex = new Vertex();
//         vertices.add(newVertex);
//         adjacencyList.put(newVertex, new ArrayList<>());
//         vertexCount++;
//         return newVertex;
//     }

//     // Adds an edge between two vertices and returns the edge
//     public Edge addEdge(Vertex u, Vertex v, double distance) {
//         if (!adjacencyList.containsKey(u) || !adjacencyList.containsKey(v)) {
//             throw new IllegalArgumentException("Both vertices must exist in the graph.");
//         }
//         Edge edge = new Edge(u, v, distance);
//         adjacencyList.get(u).add(edge);
//         adjacencyList.get(v).add(edge);
//         return edge;
//     }

//     // Returns the edge between two vertices if it exists
//     public Edge getEdge(Vertex u, Vertex v) {
//         if (!adjacencyList.containsKey(u) || !adjacencyList.containsKey(v)) {
//             return null;
//         }
//         for (Edge edge : adjacencyList.get(u)) {
//             if (edge.other(u).equals(v)) {
//                 return edge;
//             }
//         }
//         return null;
//     }
//     public Vertex getVertex(int i){
//         return this.vertices.get(i);
//     }

//     public boolean remove(Vertex vertex) {
//         if (!adjacencyList.containsKey(vertex)) {
//             return false;
//         }

//         // Remove all incident edges
//         for (Edge edge : new ArrayList<>(adjacencyList.get(vertex))) {
//             remove(edge);
//         }

//         adjacencyList.remove(vertex);
//         vertices.remove(vertex);
//         vertexCount--;
//         return true;
//     }

//     // Removes an edge from the graph. Returns true if successful.
//     public boolean remove(Edge edge) {
//         Vertex u = edge.vertices()[0];
//         Vertex v = edge.vertices()[1];

//         if (!adjacencyList.containsKey(u) || !adjacencyList.containsKey(v)) {
//             return false;
//         }

//         adjacencyList.get(u).remove(edge);
//         adjacencyList.get(v).remove(edge);
//         return true;
//     }

//     // the main algorithm 

//     public HashMap<Vertex, Double> distanceFrom(Vertex source) {
//         // Map to store the minimum distance from the source to each vertex
//         HashMap<Vertex, Double> distances = new HashMap<>();
//         // Priority queue for selecting the vertex with the smallest known distance
//         PriorityQueue<VertexDistancePair> priorityQueue = new PriorityQueue<>(Comparator.comparingDouble(VertexDistancePair::getDistance));
//         // Set to track visited vertices
//         HashSet<Vertex> visited = new HashSet<>();

//         // Initialize distances: source has distance 0, all others infinity
//         for (Vertex vertex : vertices) {
//             distances.put(vertex, Double.POSITIVE_INFINITY);
//         }
//         distances.put(source, 0.0);

//         // Add source to the priority queue
//         priorityQueue.add(new VertexDistancePair(source, 0.0));

//         // Dijkstra's algorithm
//         while (!priorityQueue.isEmpty()) {
//             // Extract the vertex with the smallest known distance
//             VertexDistancePair currentPair = priorityQueue.poll();
//             Vertex currentVertex = currentPair.getVertex();

//             // Skip if already visited
//             if (visited.contains(currentVertex)) {
//                 continue;
//             }
//             visited.add(currentVertex);

//             // Relax edges
//             for (Edge edge : adjacencyList.get(currentVertex)) {
//                 Vertex neighbor = edge.other(currentVertex);
//                 if (!visited.contains(neighbor)) {
//                     double newDistance = distances.get(currentVertex) + edge.distance();
//                     if (newDistance < distances.get(neighbor)) {
//                         distances.put(neighbor, newDistance);
//                         priorityQueue.add(new VertexDistancePair(neighbor, newDistance));
//                     }
//                 }
//             }
//         }

//         return distances;
//     }

//     // Helper class to represent a pair of a vertex and its associated distance
//     private static class VertexDistancePair {
//         private Vertex vertex;
//         private double distance;

//         public VertexDistancePair(Vertex vertex, double distance) {
//             this.vertex = vertex;
//             this.distance = distance;
//         }

//         public Vertex getVertex() {
//             return vertex;
//         }

//         public double getDistance() {
//             return distance;
//         }
//     }

//     }
import java.io.*;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.Random;

public class Graph {
    private Random generator;
    private int n;
    private double probability;
    private ArrayList<Vertex> vertices;
    private ArrayList<Edge> edges;

    public Graph() {
        this(0);
    }

    public Graph(int n) {
        this(n, 0.0);
    }

    public Graph(int n, double probability) {
        this.generator = new Random();
        this.n = n;
        this.probability = probability;
        resetGraph();
    }

    public void resetGraph() {
        this.vertices = new ArrayList<>();
        this.edges = new ArrayList<>();
        for (int id = 0; id < this.n; id++) {
            this.vertices.add(new Vertex());
        }
        Iterable<Vertex> verticesSet = this.getVertices();
        for (Vertex u : verticesSet) {
            for (Vertex v : verticesSet) {
                if (u.equals(v))
                    continue;
                if (this.getEdge(u, v) != null)
                    continue;
                if (generator.nextDouble() > this.probability)
                    continue;
                this.addEdge(u, v, 1);
            }
        }
    }

    public Iterable<Vertex> getVertices() {
        return this.vertices;
    }

    public Iterable<Edge> getEdges() {
        return this.edges;
    }

    public Vertex addVertex() {
        Vertex v = new Vertex();
        this.vertices.add(v);
        return v;
    }

    public Edge addEdge(Vertex u, Vertex v, double distance) {
        if (this.getEdge(u, v) != null)
            return this.getEdge(u, v);
        if (this.getEdge(v, u) != null) {
            return this.getEdge(u, v);
        }
        Edge e = new Edge(u, v, distance);
        u.addEdge(e);
        v.addEdge(e);
        this.edges.add(e);
        return e;
    }

    public Vertex getVertex(int id) {
        return this.vertices.get(id);
    }

    public Edge getEdge(Vertex u, Vertex v) {
        return u.getEdgeTo(v);
    }

    public boolean remove(Vertex vertex) {
        if (!this.vertices.remove(vertex))
            return false;
        for (Edge e : vertex.incidentEdges()) {
            vertex.removeEdge(e);
            e.other(vertex).removeEdge(e);
        }
        return true;
    }

    public boolean remove(Edge edge) {
        boolean flag1 = this.edges.remove(edge);
        if (flag1) {
            this.edges.remove(edge);
            Vertex[] vertices = edge.vertices();
            vertices[0].removeEdge(edge);
            vertices[1].removeEdge(edge);
        }
        return flag1;
    }

    public void dijkstra(Vertex source, HashMap<Vertex, Double> distance, HashMap<Vertex, Vertex> prev) {
        PriorityQueue<Vertex> q = new PriorityQueue<>(new Comparator<Vertex>() {
            public int compare(Vertex u, Vertex v) {
                return distance.get(u).compareTo(distance.get(v));
            }
        });
        for (Vertex v : this.getVertices())
            distance.put(v, Double.POSITIVE_INFINITY);
        distance.put(source, 0.0);

        q.offer(source);
        while (!q.isEmpty()) {
            Vertex v = q.poll();
            if (prev.get(v) != null)
                continue;
            for (Edge e : v.incidentEdges()) {
                double w = distance.get(v) + e.distance();
                Vertex u = e.other(v);
                if (w < distance.get(u)) {
                    distance.put(u, w);
                    prev.put(u, v);
                    q.offer(u);
                }
            }
        }
    }

    public HashMap<Vertex, Double> distanceFrom(Vertex source) {
        HashMap<Vertex, Double> distance = new HashMap<>();
        HashMap<Vertex, Vertex> prev = new HashMap<>();
        this.dijkstra(source, distance, prev);
        return distance;
    }

    public HashMap<Vertex, Vertex> pathFrom(Vertex source) {
        HashMap<Vertex, Double> distance = new HashMap<>();
        HashMap<Vertex, Vertex> prev = new HashMap<>();
        this.dijkstra(source, distance, prev);
        return prev;
    }

    public int size() {
        return this.vertices.size();
    }

    /*
     * *
     * A graph constructor that takes in a filename and builds
     * the graph with the number of vertices and specific edges
     * specified.
     */
    public Graph(String filename) {

        try {
            FileReader fr = new FileReader(filename);
            BufferedReader br = new BufferedReader(fr);

            vertices = new ArrayList<>();
            Integer numVertices = Integer.valueOf(br.readLine().split(": ")[1]);
            for (int i = 0; i < numVertices; i++) {
                vertices.add(new Vertex());
            }

            edges = new ArrayList<>();
            String header = br.readLine();
            String line = br.readLine();
            while (line != null) {
                String[] arr = line.split(",");
                Integer start = Integer.valueOf(arr[0]);
                Integer end = Integer.valueOf(arr[1]);

                Edge edge = new Edge(vertices.get(start), vertices.get(end), 1.);
                vertices.get(start).addEdge(edge);
                vertices.get(end).addEdge(edge);
                this.edges.add(edge);

                line = br.readLine();
            }
            br.close();
        } catch (FileNotFoundException ex) {
            System.out.println("Graph constructor:: unable to open file " + filename + ": file not found");
        } catch (IOException ex) {
            System.out.println("Graph constructor:: error reading file " + filename);
        }
    }

    public String toString() {
        return "Graph :\nVertices:\n " + this.vertices + "\nEdges: " + this.edges + "\n";
    }
}
