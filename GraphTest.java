/*
 * Bhuwan Bhandari
 * This test the graph file that is stored in this folder 
 * and then it test if our code generates a valid graph or not
 * 
 */
public class GraphTest {

    public static void main(String[] args) {
        
        testGraphFromFile();

        
        testRandomGraphEdgeFraction();
    }

    public static void testGraphFromFile() {
        
        Graph graph = new Graph("graph1.txt");

        
        if (graph.size() == 4) {
            System.out.println("Test 1 Passed: Correct number of vertices.");
        } else {
            System.out.println("Test 1 Failed: Incorrect number of vertices.");
        }

       
        int edgeCount = 0;
        for (Edge edge : graph.getEdges()) {
            edgeCount++;
        }
        
        if (edgeCount == 4) {
            System.out.println("Test 1 Passed: Correct number of edges.");
        } else {
            System.out.println("Test 1 Failed: Incorrect number of edges.");
        }
    }

    public static void testRandomGraphEdgeFraction() {
      
        int n = 10;
        double p = 0.3;

      
        Graph graph = new Graph(n, p);

        
        int totalEdges = n * (n - 1) / 2;

        
        int edgeCount = 0;
        for (Edge edge : graph.getEdges()) {
            edgeCount++;
        }

        
        double expectedEdgeCount = p * totalEdges;
        if (edgeCount >= expectedEdgeCount * 0.8 && edgeCount <= expectedEdgeCount * 1.2) {
            System.out.println("Test 2 Passed: Correct number of edges within expected range.");
        } else {
            System.out.println("Test 2 Failed: Incorrect number of edges.");
        }
    }
}
