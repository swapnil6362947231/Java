package ClassANDObjects;

public class DefaultConstructor {

    int x;
    int y;
    char c;
    boolean b;
    String str;

    DefaultConstructor(){
        System.out.println("Default Constructor Is Executed........");
    }

    public static void main(String[] args) {

        DefaultConstructor c=new DefaultConstructor();
        System.out.println(c.x);
        System.out.println(c.y);
        System.out.println(c.b);
        System.out.println(c.c);
        System.out.println(c.str);


    }
}
