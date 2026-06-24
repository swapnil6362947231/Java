package DSA;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Test {

    public static void main(String[] args) {

        //rotateArr(new int[]{1,2,3,4,5},2);
       // System.out.println(5%2);
        //System.out.println( countZeroes(new int[]{1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0}));
       // System.out.println(findDuplicates(new int[]{2, 3, 1, 2, 3}));

    }

    static void rotateArr(int arr[], int d) {
        // code here

        for(int i=0;i<d;i++){

            int temp=arr[0],j;
            for( j=0;j<arr.length-1;j++){

                arr[j]=arr[j+1];
            }
            arr[j]=temp;
        }

        System.out.println(Arrays.toString(arr));
    }

    static int countZeroes(int[] arr) {

        int fzero=-1;
        int s=0;
        int e= arr.length-1;

        while (s<=e){

            int m=(s+e)/2;

            if(arr[m]==0){
                fzero=m;
                e=m-1;
            }
            else {
                s=m+1;
            }
        }
         if (fzero==-1) return 0;
         return arr.length-fzero;

    }


   static public ArrayList<Integer> findDuplicates(int[] arr) {
        // code here

       ArrayList<Integer> l =new ArrayList<>();
       Set<Integer> s=new HashSet<>();

       for(int i=0;i< arr.length;i++){

           if(s.contains(arr[i])){
               l.add(arr[i]);
           }
           else{
               s.add(arr[i]);
           }
       }

      return l;
    }


    static int maxProfit(int[] prices) {

        int minPrice = Integer.MAX_VALUE;
        int maxProfit = 0;

        for (int price : prices) {

            // Buy at lowest price
            if (price < minPrice) {
                minPrice = price;
            }

            // Sell today
            int profit = price - minPrice;

            // Store best profit
            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }
        return maxProfit;
    }


}
