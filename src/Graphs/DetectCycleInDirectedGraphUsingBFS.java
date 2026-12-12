package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class DetectCycleInDirectedGraphUsingBFS
{
    public static boolean isCycle(ArrayList<ArrayList<Integer>> adj, int v)
    {
        int indegree[]=new int[v+1];
        for(int i=0;i<=v;i++) {
            for (int it : adj.get(i)) {
                indegree[it]++;
            }
        }
        Queue<Integer> q=new LinkedList<>();
        for(int i=1;i<=v;i++) {
            if(indegree[i]==0) {
                q.add(i);
            }
        }
        int count=0;
        while(!q.isEmpty()) {
            int node = q.poll();
            count++;
            for (int it : adj.get(node)) {
                indegree[it]--;
                if (indegree[it] == 0) {
                    q.add(it);
                }
            }
        }
        if (count == v) {
            return false;
        }

        return true;
    }


    public static void main(String[] args)
    {
        int v = 5;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i <=v; i++) {
            adj.add(new ArrayList<>());
        }

        adj.get(1).add(2);
        adj.get(2).add(3);
        adj.get(3).add(4);
        adj.get(3).add(5);
        adj.get(4).add(2);


        System.out.println("Is there a cycle in this directed graph?: "+isCycle(adj,v));

    }
}
