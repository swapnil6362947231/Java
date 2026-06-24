package DSA;

import java.util.Arrays;
import java.util.Scanner;

public class MulArray {

    public static void main(String[] args) {


        int [][] a={
                {1,2,3,4,5},
                {7,8,9},
                {10,11,12,13,14,15}
        };

        for(int i=0;i<a.length;i++){

            for(int j=0;j<a[i].length;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        for(int val[]:a){
            System.out.println(Arrays.toString(val));
        }



        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Number Of Rows:");
        int r=sc.nextInt();
        System.out.println("Enter Number Of Column:");
        int c= sc.nextInt();

        int [][] myarr= new  int[r][c];

        System.out.println("Enter Array Element:");

        for(int i=0;i< myarr.length;i++){

            for(int j=0;j<myarr[i].length;j++){
                myarr[i][j]=sc.nextInt();
            }
            System.out.println();
        }

        for(int i=0;i< myarr.length;i++){

            for(int j=0;j<myarr[i].length;j++){
                System.out.print(myarr[i][j]+" ");
            }
            System.out.println();
        }


        for(int arr[]:myarr){
            System.out.println(Arrays.toString(arr));
        }


    }

}
