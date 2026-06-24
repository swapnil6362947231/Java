package BsicQuetions;

import java.util.Arrays;
import java.util.Scanner;

public class CountBit {

    public static void main(String[] args) {

        Scanner sc =new Scanner(System.in);
        int num = sc.nextInt();

        System.out.println(Arrays.toString(countBit(num)));
    }
    public static int [] countBit(int n){

        int b[] =new int[n+1];

        for(int i=0;i<=n;i++){

            b[i] = b[i>>1]  +(i & 1);
        }

        return b;
    }
}
