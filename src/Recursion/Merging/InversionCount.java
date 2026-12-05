//Given an array of integers arr[]. You have to find the Inversion Count of the array. Inversion count is the number of pairs of elements (i, j) such that i < j and arr[i] > arr[j].
package Recursion.Merging;

public class InversionCount
{
        public static int inversionCount(int arr[]) {

            int n = arr.length;
            int[] temp = new int[n];

            return mergeSort(arr, temp, 0, n - 1);
        }

        static int mergeSort(int[] arr, int[] temp,
                             int low, int high) {

            int count = 0;

            if (low < high) {

                int mid = low + (high - low) / 2;

                // Count inversions in left half
                count += mergeSort(arr, temp, low, mid);

                // Count inversions in right half
                count += mergeSort(arr, temp, mid + 1, high);

                // Count inversions while merging
                count += merge(arr, temp, low, mid, high);
            }

            return count;
        }

        static int merge(int[] arr, int[] temp,
                         int low, int mid, int high) {

            int i = low;
            int j = mid + 1;
            int k = low;

            int count = 0;

            while (i <= mid && j <= high) {

                if (arr[i] <= arr[j]) {

                    temp[k] = arr[i];
                    i++;
                }
                else {

                    temp[k] = arr[j];
                    count += (mid - i + 1);
                    j++;
                }

                k++;
            }

            // Copy remaining elements from left half
            while (i <= mid) {
                temp[k] = arr[i];
                i++;
                k++;
            }

            // Copy remaining elements from right half
            while (j <= high) {
                temp[k] = arr[j];
                j++;
                k++;
            }

            // Copy sorted elements back to original array
            for (int p = low; p <= high; p++) {
                arr[p] = temp[p];
            }

            return count;
        }

    public static void main(String[] args)
    {
        int arr[]={2, 4, 1, 3, 5};
        System.out.println(inversionCount(arr));

    }
}

