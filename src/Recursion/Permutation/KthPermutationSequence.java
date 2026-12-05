//Given two integers n and k, find the k-th permutation sequence of the first n natural numbers arranged in lexicographical order. Return the answer as a string.
package Recursion.Permutation;

import java.util.ArrayList;
import java.util.List;

public class KthPermutationSequence
{
    public static String theKthPermutation(int n, int k)
    {
        int fact=1;
        List<Integer>numbers=new ArrayList<>();
        for(int i=1;i<n;i++)
        {
            fact=fact*i;
            numbers.add(i);
        }
        numbers.add(n);
        String ans="";
        k=k-1;
        while(true){
            ans=ans+numbers.get(k/fact);
            numbers.remove(k/fact);
            if(numbers.size()==0){
                break;
            }
            k=k%fact;
            fact=fact/numbers.size();
        }
        return ans;
    }

    public static void main(String[] args)
    {
        int n=4;
        int k=17;
        System.out.println(theKthPermutation(n,k));

    }

}
