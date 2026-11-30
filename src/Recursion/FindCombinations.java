//Given an array arr[] of distinct integers and a target, find all unique combinations in the array where the sum is equal to target. The same number may be chosen from the array any number of times to make target.
package Recursion;

import java.util.ArrayList;
import java.util.List;

public class FindCombinations
{
    public static void findCombinations(int ind, int arr[], int target, List<List<Integer>> result,List<Integer>ds){
        if(ind == arr.length)
        {
            if(target == 0)
            {
                result.add(new ArrayList<>(ds));
            }
            return;
        }
        if(arr[ind] <= target){
            ds.add(arr[ind]);
            findCombinations(ind,arr,target-arr[ind],result,ds);
            ds.remove(ds.size()-1);
        }
        findCombinations(ind+1,arr,target,result,ds);
    }
    public static List<List<Integer>>combinationSum(int[]candidates,int target){
        List<List<Integer>>ans=new ArrayList<>();
        findCombinations(0,candidates,target,ans,new ArrayList<>());
        return ans;
    }

   public static void main(String[] args)
   {
       int arr[]={2,3,6,7};
       int target=7;
       System.out.println(combinationSum(arr,target));

   }
}
