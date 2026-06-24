package BsicQuetions;

public class Combination {

    public static void main(String[] args) {
        // nCr = n! / (r! * (n-r)!)

        int res = findfact(5) / (findfact(3) * findfact(5 - 3));
        System.out.println("Combination: " + res);
    }

    public static int findfact(int num) {
        int f = 1;

        for (int i = 1; i <= num; i++) {
            f = f * i;
        }
        return f;
    }
}
