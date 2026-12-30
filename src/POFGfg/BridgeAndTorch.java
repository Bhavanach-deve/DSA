package POFGfg;

import java.util.Arrays;

public class BridgeAndTorch
{
    public static int minTime(int[] times) {
        Arrays.sort(times);
        int totalTime=0;

        int n=times.length;

        while(n>=4){
            int option1=times[n-1]+times[n-2]+2*times[0];
            int option2=times[n-1]+times[0]+2*times[1];

            totalTime=totalTime+Math.min(option1,option2);
            n=n-2;
        }
        if(n==3){
            totalTime+=times[0]+times[1]+times[2];
        }else if(n==2){
            totalTime+=times[1];
        }else if(n==1){
            totalTime+=times[0];
        }
        return totalTime;
    }

    public static void main(String[] args)
    {
        int arr[]={1,2,5,8};
        System.out.println(minTime(arr));

    }
}
