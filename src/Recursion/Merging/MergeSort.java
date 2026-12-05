package Recursion.Merging;

import java.util.ArrayList;
import java.util.Arrays;

public class MergeSort
{
    public static void merge(int arr[],int low,int high)
    {
        if(low>=high){
            return;
        }
        int mid=low+(high-low)/2;
        merge(arr,low,mid);
        merge(arr,mid+1,high);
        join(arr,low,mid,high);

    }
    public static void join(int arr[],int low, int mid, int high) {
        ArrayList<Integer> res = new ArrayList<>();
        int left=low;
        int right=mid+1;
        while (left <= mid && right <= high) {
            if (arr[left] <= arr[right]) {
                res.add(arr[left]);
                left++;
            } else {
                res.add(arr[right]);
                right++;
            }
        }
        while (left <= mid) {
                res.add(arr[left]);
                left++;
            }
            while (right <= high) {
                res.add(arr[right]);
                right++;
            }
            for(int i = low; i<=high;i++)
            {
                arr[i] = res.get(i - low);
            }
    }

    public static void main(String[] args)
        {
            int arr[]={3,2,4,1,3};
            merge(arr,0,arr.length-1);
            System.out.println(Arrays.toString(arr));

        }

    }
