//Consider a directed graph whose vertices are numbered from 1 to n. There is an edge from a vertex i to a vertex j if and only if either j = i + 1 or j = 3 * i.
// The task is to find the minimum number of edges in a path from vertex 1 to vertex n.
package Graphs.Basics;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

public class ShortestPathFrom1ToN
{
    public static int minimumStep(int n)
    {
       if(n==1)
       {
           return 0;
       }
       int[]dist=new int[n+1];
       Arrays.fill(dist,-1);

       Queue<Integer> q=new LinkedList<>();

       q.add(1);
       dist[1]=0;

       while(!q.isEmpty())
       {
           int node=q.poll();

           int next1=node+1;

           if(next1<=n && dist[next1]==-1){
               dist[next1]=dist[node]+1;

               if(next1==n){
                   return dist[next1];
               }
               q.add(next1);
           }
           if(node<=n/3){
               int next2=node*3;

               if(dist[next2]==-1){
                   dist[next2]=dist[node]+1;

                   if(next2==n){
                       return dist[next2];
                   }
                   q.add(next2);
               }
           }

       }
       return -1;

    }
    public static int optimizedMinimumStep(int n)
    {
      int count=0;

      while(n>1){
          if(n%3==0){
              n=n/3;
          }
          else{
              n=n-1;
          }
          count++;
      }
      return count;
    }

   public static void main(String[] args)
   {
       System.out.println(minimumStep(4));

       System.out.println(optimizedMinimumStep(4));
    }
}
