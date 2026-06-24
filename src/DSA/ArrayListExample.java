package DSA;

import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {

    public static void main(String[] args) {


        ArrayList<Integer> a=new ArrayList<>();

        a.add(1);
        a.add(2);
        a.add(3);
        a.add(4);

        System.out.println(a);
        System.out.println(a.contains(2));
        a.set(1,1000);
        System.out.println(a);
        System.out.println(a.get(2));
        a.remove(0);
        System.out.println(a);

        ArrayList<Integer> arr=new ArrayList<>();

        System.out.println("Enter Number Of Elements:");
        Scanner sc=new Scanner(System.in);
        int num= sc.nextInt();
        
        for(int i=0;i<num;i++){
            arr.add(sc.nextInt());
        }

        for(int i=0;i< arr.size();i++){
            System.out.print(arr.get(i)+" ");
        }
    }
}
