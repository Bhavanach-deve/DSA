/*
Given n tasks, labeled from 0 to n - 1 and a 2d array prerequisites, pre[][] where pre[i] = [x, y] indicates that task y must be completed before task x. Find an ordering of tasks in which all the tasks can be completed.

Note: There may be multiple correct orders, you just need to return any one of them. If it is impossible to finish all tasks, return an empty array. The Driver code will print true if you return any correct order of tasks else it will print false.
 */
package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class CourseScheduling {

    public static ArrayList<Integer> findOrder(int n, int[][] pre) {

        // Step 1: Create adjacency list
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < n; i++) {
            adj.add(new ArrayList<>());
        }

        // Step 2: Build directed graph
        for(int i = 0; i < pre.length; i++) {

            int task = pre[i][0];
            int prerequisite = pre[i][1];

            adj.get(prerequisite).add(task);
        }

        // Step 3: Calculate indegree
        int indegree[] = new int[n];

        for(int i = 0; i < n; i++) {
            for(int it : adj.get(i)) {
                indegree[it]++;
            }
        }

        // Step 4: Add zero-indegree vertices
        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < n; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 5: Kahn's BFS
        ArrayList<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()) {

            int node = q.poll();

            ans.add(node);

            for(int it : adj.get(node)) {

                indegree[it]--;

                if(indegree[it] == 0) {
                    q.add(it);
                }
            }
        }

        // Step 6: Check whether all tasks were completed
        if(ans.size() != n) {
            return new ArrayList<>();
        }

        return ans;
    }

    public static void main(String[] args) {

        int n = 4;

        int pre[][] = {
                {2, 0},
                {2, 1},
                {3, 2}
        };

        System.out.println("Course order: " + findOrder(n, pre));
    }
}
