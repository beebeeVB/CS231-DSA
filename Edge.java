/*
 * Bhuwan Bhandari 
 * DSA Last project Voronoi Game
 * This defines the edges of the graph that we use to build the game
 */
public class Edge {
    private final Vertex vertex1;
    private final Vertex vertex2;
    private final double distance;


    public Edge(Vertex vertex1, Vertex vertex2, double distance){
        this.vertex1 = vertex1;
        this.vertex2 = vertex2;
        this.distance = distance;
    }

    public boolean connects(Vertex v1, Vertex v2) {
        return (vertex1 == v1 && vertex2 == v2) || (vertex1 == v2 && vertex2 == v1);
    }

    // Returns the other vertex connected to the given vertex.
    public Vertex getOtherVertex(Vertex vertex) {
        if (vertex == vertex1) return vertex2;
        if (vertex == vertex2) return vertex1;
        throw new IllegalArgumentException("Vertex is not part of this edge");
    }

    public double distance(){
        return this.distance;
    }

    public Vertex other(Vertex vertex){
        if(vertex == vertex1){
            return vertex2;
        }else if (vertex == vertex2){
            return vertex1;
        }
        return null;
    }
    public Vertex[] vertices(){
        return new Vertex[] {vertex1, vertex2};
    }

    public Object getU() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getU'");
    }

    
    
}
