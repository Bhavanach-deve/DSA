//Given a directed graph with V nodes, and the graph's edges are represented as a 2D array, edges[][]. Each row in the array represents a directed edge (u, v), meaning there is a directed edge from node u to node v. If there is a directed edge from u to v, it means that u depends on v. The Number of Dependencies (NoD) for a node x is the total count of nodes that x depends upon.
//
//Your task is to calculate the sum of the Number of Dependencies (NoD) for all nodes in the graph.

package Graphs.Basics;

import java.util.ArrayList;

public class SumofDependenciesInGraph
{
    public static int sumOfDependencies(int V, int[][] edges)
    {
        return edges.length;

    }

    public static void main(String[] args)
    {
        int nodes[][]={{0,2},{0,3},{1,3},{2,3}};
        System.out.println(sumOfDependencies(4, nodes));


    }
}
