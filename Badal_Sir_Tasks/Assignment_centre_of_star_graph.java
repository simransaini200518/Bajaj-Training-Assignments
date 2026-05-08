import java.util.*;
class Assignment_centre_of_star_graph {
    public int findCenter(int[][] graphEdges) {
        // Extract nodes from the first two edges
        int firstNodeEdge1 = graphEdges[0][0];
        int secondNodeEdge1 = graphEdges[0][1];
        int firstNodeEdge2 = graphEdges[1][0];
        int secondNodeEdge2 = graphEdges[1][1];

        // The center node must be present in both edges
        if (firstNodeEdge1 == firstNodeEdge2 || firstNodeEdge1 == secondNodeEdge2) {
            return firstNodeEdge1;
        } else {
            return secondNodeEdge1;
        }
    }
}