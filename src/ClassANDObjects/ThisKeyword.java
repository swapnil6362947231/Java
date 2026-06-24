package ClassANDObjects;

public class ThisKeyword {

    int id;
    String name;
    int age;

    ThisKeyword(int id){
        this(3,"Kumar",23);
        this.id=id;


    }

    ThisKeyword(int id,String name){
        this.id=id;
        this.name=name;

    }

    ThisKeyword(int id,String name,int age){

        this.id=id;
        this.name=name;
        this.age=age;

        System.out.println(id+" "+name+" "+age);
    }

    public void  Print(){
        System.out.println(id+" "+name);
    }

    public  void fun(){
        System.out.println("Function is executed........");
        this.fun2();
    }
    public void fun2(){
        System.out.println("Function 2 is executed........");
    }


    public static void main(String[] args) {


        ThisKeyword t=new ThisKeyword(1);
        t.Print();
        ThisKeyword t2=new ThisKeyword(2,"Swapnil");
        t2.Print();
        t2.fun();


    }
}
