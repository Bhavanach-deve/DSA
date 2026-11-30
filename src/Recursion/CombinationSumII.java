// Given a collection of candidate numbers (candidates) and a target number (target), find all unique combinations in candidates where the candidate numbers sum to target.
//Each number in candidates may only be used once in the combination.
//Note: The solution set must not contain duplicate combinations.
package Recursion;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CombinationSumII
{
    public static void findCombinations(int ind,int arr[],int target,List<List<Integer>>res,List<Integer>ds)
    {
        if(target==0){
            res.add(new ArrayList<>(ds));
            return;
        }
        for(int i=ind;i<arr.length;i++){
            //Skip duplicate elements at the same recursion depth
            if(i>ind && arr[i]==arr[i-1]){
                continue;
            }
            //Since the array is sorted, no further elements can fit
            if(arr[i]>target){
                break;
            }
            ds.add(arr[i]);
            findCombinations(i+1,arr,target-arr[i],res,ds);
            ds.remove(ds.size()-1);
        }


    }
    public static List<List<Integer>>combinationSum2(int[] arr,int target)
    {
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(arr);
        findCombinations(0,arr,target,ans,new ArrayList<>());
        return ans;
    }

    public static void main(String[] args)
    {
        int arr[]={1,1,1,2,2};
        int target=4;
        System.out.println(combinationSum2(arr,target));


    }
}
