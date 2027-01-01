package Graphs.DisjointSet;

class DisjointSet{
    int parent[];
    int size[];

    public DisjointSet(int n){
        parent=new int[n];
        size=new int[n];

        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }

    }
    public int findUPar(int node){
        if(node==parent[node]){
            return node;
        }
        return parent[node]=findUPar(parent[node]);
    }
    public void unionBySize(int u,int v){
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
}

public class NoOfOperationsToMakeNetworkConnected
{
    public static int Solve(int V,int[][]edge)
    {
        DisjointSet ds=new DisjointSet(V);
        int countExtras=0;
        int m= edge.length;
        for(int i=0;i<m;i++){
            int u=edge[i][0];
            int v=edge[i][1];
            if(ds.findUPar(u)==ds.findUPar(v)){
                countExtras++;
            }else{
                ds.unionBySize(u,v);
            }
        }
        int countC=0;
        for(int i=0;i<V;i++){
            if(ds.parent[i]==i){
                countC++;
            }
        }
        int ans=countC-1;
        if(countExtras>=ans){
            return ans;
        }
        return -1;
    }


    public static void main(String[] args)
    {
        int V=4;
        int edges[][]={{0,1},{0,2},{1,2}};
        System.out.println(Solve(V,edges));



    }
}
