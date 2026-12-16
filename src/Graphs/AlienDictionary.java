
package Graphs;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class AlienDictionary {

    public static String findOrder(String[] words) {

        int N = words.length;

        // Step 1: Create graph and track unique characters
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < 26; i++) {
            adj.add(new ArrayList<>());
        }
        //
        // Avoid adding duplicate edges

        boolean present[] = new boolean[26];
        int uniqueCount = 0;

        for(int i = 0; i < N; i++) {
            for(int j = 0; j < words[i].length(); j++) {

                int ch = words[i].charAt(j) - 'a';

                if(!present[ch]) {
                    present[ch] = true;
                    uniqueCount++;
                }
            }
        }

        // Step 2: Build graph using adjacent words
        for(int i = 0; i < N - 1; i++) {

            String s1 = words[i];
            String s2 = words[i + 1];

            int len = Math.min(s1.length(), s2.length());

            boolean foundDifference = false;

            for(int ptr = 0; ptr < len; ptr++) {

                if(s1.charAt(ptr) != s2.charAt(ptr)) {

                    int u = s1.charAt(ptr) - 'a';
                    int v = s2.charAt(ptr) - 'a';

                    adj.get(u).add(v);

                    foundDifference = true;
                    break;
                }
            }

            // Invalid prefix case
            if(!foundDifference && s1.length() > s2.length()) {
                return "";
            }
        }

        // Step 3: Perform topological sorting
        int indegree[] = new int[26];

        for(int i = 0; i < 26; i++) {
            for(int it : adj.get(i)) {
                indegree[it]++;
            }
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < 26; i++) {
            if(present[i] && indegree[i] == 0) {
                q.add(i);
            }
        }

        StringBuilder ans = new StringBuilder();

        while(!q.isEmpty()) {

            int node = q.poll();

            ans.append((char)(node + 'a'));

            for(int it : adj.get(node)) {

                indegree[it]--;

                if(indegree[it] == 0) {
                    q.add(it);
                }
            }
        }

        // Step 4: Cycle detection
        if(ans.length() != uniqueCount) {
            return "";
        }

        return ans.toString();
    }

    public static void main(String[] args)
    {
        String[] words1 = {
                "baa", "abcd", "abca", "cab", "cad"
        };

        String[] words2 = {
                "caa", "aaa", "aab"
        };

        String[] words3 = {
                "ab", "cd", "ef", "ad"
        };

        String[] words4 = {
                "abcd", "abc"
        };

        System.out.println("Example 1: " + findOrder(words1));
        System.out.println("Example 2: " + findOrder(words2));
        System.out.println("Example 3: " + findOrder(words3));
        System.out.println("Example 4: " + findOrder(words4));
    }

}
