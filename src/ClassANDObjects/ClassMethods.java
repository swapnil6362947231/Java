package ClassANDObjects;

public class ClassMethods {

    public void run(){
        System.out.println("Something is running.......");
    }

    public void fun(){
        System.out.println("Iam a Function.....");
    }

    public void print(int num){
        System.out.println(num);
    }

    public static void main(String[] args) {

               ClassMethods s1=new ClassMethods();
               s1.run();
               s1.fun();
               s1.print(200);

               ClassMethods s2=new ClassMethods();
               s2.run();
               s2.fun();
               s2.print(500);
    }
}
