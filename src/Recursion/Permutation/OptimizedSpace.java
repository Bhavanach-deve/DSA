package Recursion.Permutation;

import java.util.ArrayList;
import java.util.List;

class Solution
{
    public void recurrPermute(int index,int[]nums,List<List<Integer>>ans){
        if(index==nums.length){
            List<Integer> ds=new ArrayList<>();
            for(int i=0;i<nums.length;i++){
                ds.add(nums[i]);
            }
            ans.add(new ArrayList<>(ds));
            return;
        }
        for(int i=index;i<nums.length;i++){
            swap(i,index,nums);
            recurrPermute(index+1,nums,ans);
            swap(i,index,nums);
        }
    }
    public void swap(int i,int j,int[]nums){
        int temp=nums[i];
        nums[i]=nums[j];
        nums[j]=temp;
    }
    public List<List<Integer>>permute(int[] nums)
    {
        List<List<Integer>> ans=new ArrayList<>();
        recurrPermute(0,nums,ans);
        return ans;
    }
}

public class OptimizedSpace
{
    public static void main(String[] args)
    {
        Solution s=new Solution();
        System.out.println(s.permute(new int[]{1,2,3,4}));
    }
}
