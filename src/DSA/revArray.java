package DSA;

import java.util.ArrayList;
import java.util.Arrays;

public class revArray {
    public static void main(String[] args) {

        reverseArray(new int[]{1, 4, 3, 2, 6, 5});
    }

        public  static  void reverseArray(int arr[]) {
            // code here

            int [] a=new int[arr.length];



            for(int i=arr.length-1;i>=0;i--){
                a[i]=arr[i];
            }

            System.out.println(Arrays.toString(a));


        }

}
