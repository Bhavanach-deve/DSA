// Given an array arr[], with starting index low and ending index high, complete the functions partition() and quickSort() so that the array becomes sorted in ascending order.
package Recursion;

import java.util.Arrays;

public class QuickSort
{
    public static void quickSort(int arr[], int low,int high)
    {
        if(low<high)
        {
            int partitionIndex = partition(arr,low,high);
            quickSort(arr,low,partitionIndex-1);
            quickSort(arr,partitionIndex+1,high);
        }

    }
    public static int partition(int arr[],int low,int high)
    {
        int pivot=arr[low];
        int i=low;
        int j=high;
        while(i<j){
            while(i<=high-1&& arr[i]<=pivot){
                i++;

            }
            while(j >= low + 1 && arr[j] > pivot){
                j--;
            }
            if(i<j){
                int temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
            }
        }
        int temp=arr[low];
        arr[low]=arr[j];
        arr[j]=temp;

        return j;

    }

    public static void main(String[] args)
    {
        int arr[]={4,6,2,5,7,9,1,3};
        quickSort(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));

    }
}
