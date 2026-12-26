//Given a weighted directed graph, represented by an adjacency matrix dist[][], where dist[i][j] represents the weight of the edge from node i to node j. If there is no direct edge, dist[i][j] is set to a large value (i.e., 108) to represent infinity.
//The graph may contain negative edge weights, but it does not contain any negative weight cycles.
//
//Find the shortest distance between every pair of nodes i and j in the graph.
//
//Note: Modify the distances for every pair in place.

package Graphs;

public class FloydWarshallAlgorithm
{
    public static void floydWarshall(int[][] dist)
    {
        int n= dist.length;
        int INF=(int)1e8;
        for (int k = 0; k < n; k++) {

            // Source vertex
            for (int i = 0; i < n; i++) {

                // Destination vertex
                for (int j = 0; j < n; j++) {

                    if (dist[i][k] != INF &&
                            dist[k][j] != INF) {

                        dist[i][j] = Math.min(
                                dist[i][j],
                                dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }

    }

    public static void main(String[] args)
    {
        int infi=(int)1e8;
        int edges[][]={{0, 4, infi, 5, infi}, {infi, 0, 1, infi, 6}, {2, infi, 0, 3, infi}, {infi, infi, 1, 0, 2}, {1, infi, infi, 4, 0}};

        floydWarshall(edges);

        for(int i=0;i< edges.length;i++){
            for(int j=0;j< edges[0].length;j++){
                System.out.print(edges[i][j]+" ");
            }
            System.out.println();
        }

    }
}
