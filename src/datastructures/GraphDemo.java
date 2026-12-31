package datastructures;

public class GraphDemo {
    public static void main(String[] args) {
        //edges of the directed graph
        int[][] e = {{1,1},{1,2},{1,4},{2,3},{2,4},{2,5},{3,6},{4,1},{5,6},{6,4}};

        //vertex 1 is at index 0, so we subtract 1
        int[][] matrix = new int[6][6];
        for (int i = 0; i < e.length; i++)
            matrix[e[i][0] - 1][e[i][1] - 1] = 1;

        MatrixGraph m = new MatrixGraph();
        for (int v = 0; v < matrix.length; v++) {
            System.out.println("Vertex " + (v + 1));
            System.out.println("In degree: " + m.inDegree(v, matrix));
            System.out.println("Out degree: " + m.outDegree(v, matrix));
            for (int item : m.adjacent(v, matrix))
                System.out.println("Adjacent: " + (item + 1));
        }
    }
}
