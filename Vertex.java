/*
 * Bhuwan Bhandari
 * Voronoi Game 
 * Data Structure and Algorithm
 * This file defines the vertex which are used to create the graph
 */
import java.util.HashSet;
import java.util.Set;
public class Vertex{
   private final Set<Edge> edges;
    public Vertex(){
        this.edges = new HashSet<>();
    }
    

    public Edge getEdgeTo(Vertex vertex){
        for(Edge edge: edges){
            if(edge.connects(this, vertex)){
                return edge;
            }
        }
        return null;

    }

    public void addEdge(Edge edge){
        edges.add(edge);

    }

    public boolean removeEdge(Edge edge){
        return edges.remove(edge);

    }
    public Iterable<Vertex> adjacentVertices(){
        Set<Vertex> adjacent = new HashSet<>();
        for(Edge edge: edges){
            adjacent.add(edge.getOtherVertex(this));
        }
        return adjacent;
    }

    public Iterable<Edge> incidentEdges(){
        return edges;

    }

}