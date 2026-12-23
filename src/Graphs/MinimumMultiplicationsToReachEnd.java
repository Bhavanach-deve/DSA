// Given two integers, start and end, along with an array of integers arr[]. In one operation, you can multiply the current value by any element from arr[], and then take the result modulo 1000 to obtain a new value.
//
//Find the minimum steps in which end can be achieved starting from start. If it is not possible to reach end, then return -1.
//
//Examples :
//
//Input: arr[] = [2, 5, 7], start = 3, end = 30
//Output: 2
//Explanation:
//Step 1: 3*2 = 6 % 1000 = 6
//Step 2: 6*5 = 30 % 1000 = 30


package Graphs;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class MinimumMultiplicationsToReachEnd {
    public static int minSteps(int[] arr, int start, int end) {

        if (start == end) {
            return 0;
        }

        int[] dist = new int[1000];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();

        q.add(start);
        dist[start] = 0;

        while (!q.isEmpty()) {

            int current = q.poll();

            for (int i = 0; i < arr.length; i++) {

                int next = (current * arr[i]) % 1000;

                if (dist[next] == -1) {

                    dist[next] = dist[current] + 1;

                    if (next == end) {
                        return dist[next];
                    }

                    q.add(next);
                }
            }
        }
        return -1;
    }
    public static void main(String[] args)
    {
        int arr[]={3,4,65};
        int start=7;
        int end=175;

        System.out.println(minSteps(arr,start,end));

    }
}
