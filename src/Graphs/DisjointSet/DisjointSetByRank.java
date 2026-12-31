package Graphs.DisjointSet;

import java.util.Arrays;

public class DisjointSetByRank
{
        int[] parent;
        int[] rank;

        public DisjointSetByRank(int n) {

            parent = new int[n];
            rank = new int[n];

            for (int i = 0; i < n; i++) {

                parent[i] = i;
                rank[i] = 0;
            }
        }

        // Find ultimate parent with path compression
        public int findUPar(int node) {

            if (node == parent[node]) {
                return node;
            }

            return parent[node] = findUPar(parent[node]);
        }

        // Union by Rank
        public void unionByRank(int u, int v) {

            int ulp_u = findUPar(u);
            int ulp_v = findUPar(v);

            if (ulp_u == ulp_v) {
                return;
            }

            if (rank[ulp_u] < rank[ulp_v]) {

                parent[ulp_u] = ulp_v;

            } else if (rank[ulp_u] > rank[ulp_v]) {

                parent[ulp_v] = ulp_u;

            } else {

                parent[ulp_v] = ulp_u;

                rank[ulp_u]++;
            }
        }

        public boolean isConnected(int u, int v) {
            return findUPar(u) == findUPar(v);
        }

        public static void main(String[] args) {

            DisjointSetByRank ds = new DisjointSetByRank(7);

            ds.unionByRank(0, 1);
            ds.unionByRank(1, 2);
            ds.unionByRank(3, 4);
            ds.unionByRank(5, 6);
            ds.unionByRank(4, 5);

            System.out.println(ds.isConnected(2, 6));

            ds.unionByRank(2, 6);

            System.out.println(ds.isConnected(2, 6));

            System.out.println("Parent: " + Arrays.toString(ds.parent));

            System.out.println("Rank: " + Arrays.toString(ds.rank));
        }
    }
