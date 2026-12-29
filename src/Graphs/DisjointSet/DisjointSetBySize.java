package Graphs.DisjointSet;

import java.util.Arrays;

public class DisjointSetBySize
{
    int parent[];
    int size[];

    public DisjointSetBySize(int n){
        parent=new int[n];
        size=new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;

        }

    }
    //find ultimate parent with path compression
    public int findUPar(int node) {

        if (node == parent[node]) {
            return node;
        }

        return parent[node] = findUPar(parent[node]);
    }

    // Union by Size
    public void unionBySize(int u, int v) {

        int ulp_u = findUPar(u);
        int ulp_v = findUPar(v);

        if (ulp_u == ulp_v) {
            return;
        }

        if (size[ulp_u] < size[ulp_v]) {

            parent[ulp_u] = ulp_v;

            size[ulp_v] += size[ulp_u];

        } else {

            parent[ulp_v] = ulp_u;

            size[ulp_u] += size[ulp_v];
        }
    }

    public boolean isConnected(int u, int v) {
        return findUPar(u) == findUPar(v);
    }

    public int getSize(int node) {
        return size[findUPar(node)];
    }

    public static void main(String[] args) {

        DisjointSetBySize ds = new DisjointSetBySize(7);

        ds.unionBySize(0, 1);
        ds.unionBySize(1, 2);
        ds.unionBySize(3, 4);
        ds.unionBySize(5, 6);
        ds.unionBySize(4, 5);


        System.out.println(ds.isConnected(2, 6));

        ds.unionBySize(2, 6);

        System.out.println(ds.isConnected(2, 6));

        System.out.println("Component size: " + ds.getSize(0));

        System.out.println("Parent: " + Arrays.toString(ds.parent));

        System.out.println("Size: " + Arrays.toString(ds.size));
    }
}
