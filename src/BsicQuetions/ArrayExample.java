package BsicQuetions;

import java.util.Arrays;
import java.util.Scanner;

public class ArrayExample {

    public static void main(String[] args) {


        Scanner sc =new Scanner(System.in);
        System.out.println("Enter Size Of Array");
        int s=sc.nextInt();

        int[] a=new int[s];

        System.out.println("Enter Array Elementes:");
        for(int i=0;i< a.length;i++){
            a[i]=sc.nextInt();
        }

        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
        for(int val:a){
            System.out.print(val+" ");
        }
        System.out.println();
        System.out.println(Arrays.toString(a));

        int arr[]=new int[4];
        Arrays.fill(arr,4);
        System.out.println(Arrays.toString(arr));

        int [] p={1,2,3,4};
        int [] q={1,2,3,4};

        System.out.println(p.equals(q));
        System.out.println(Arrays.compare(p,q));

        

    }
}
