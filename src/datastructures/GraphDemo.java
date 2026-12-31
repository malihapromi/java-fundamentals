package datastructures;

public class GraphDemo {
    public static void main(String[] args) {
        // Directed graph with vertices 1..6; vertex 1 is stored at index 0
        int[][] edgeList = {{1,1},{1,2},{1,4},{2,3},{2,4},{2,5},{3,6},{4,1},{5,6},{6,4}};
        int[][] matrix = new int[6][6];
        for (int[] e : edgeList)
            matrix[e[0] - 1][e[1] - 1] = 1;

        MatrixGraph m = new MatrixGraph();
        for (int v = 0; v < matrix.length; v++) {
            System.out.print("Vertex " + (v + 1) + ": in=" + m.inDegree(v, matrix) + " out=" + m.outDegree(v, matrix) + " adjacent=");
            for (int item : m.adjacent(v, matrix))
                System.out.print((item + 1) + " ");
            System.out.println();
        }
    }
}
