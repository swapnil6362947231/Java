package BsicQuetions;

public class Permutation {

    //nPr= n! /(n−r)!

    public static void main(String[] args) {

        int res=findFact(5)/findFact(5-3);
        System.out.println("Permutation:"+res);
    }

    public static int findFact(int num){

          int fact=1;

          for(int i=1;i<=num;i++){
              fact=fact*i;
          }

          return fact;
    }
}
