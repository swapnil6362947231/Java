package ClassANDObjects;

public class Constructor {

    int x=10;

    Constructor(){
        x=30;
    }

    public static void main(String[] args) {

        Constructor c=new Constructor();
        System.out.println(c.x);

    }
}
