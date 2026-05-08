
/**
 * Bhuwan Bhandari 
 * 
 * This Algorithm chooses the Vertex of maximal value based on its value 
 * and the influence of the vertex on its neigbours that does not yet
 * have a token on it.
 */
public class socratesAthenWinningAlgorithm extends VoronoiGraphPlayerAlgorithm {
    public socratesAthenWinningAlgorithm(VoronoiGraph g) {
        super(g);
    }

    public Vertex chooseVertex(int playerIndex, int numRemainingTurns) {
        Vertex out = null;
        for (Vertex v : graph.getVertices())
            if (!graph.hasToken(v) && (out == null || weightNeighbour(v) > weightNeighbour(out)))
                out = v;
        return out; 
    }

    public int weightNeighbour(Vertex v){
        int sum = graph.getValue(v); 
        for(Vertex neighbor: v.adjacentVertices()){
            sum += graph.getValue(neighbor);

        }
        return sum;
    }

}  