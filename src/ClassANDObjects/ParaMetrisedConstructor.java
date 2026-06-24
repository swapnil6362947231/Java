package ClassANDObjects;

public class ParaMetrisedConstructor {

    int id;
    String name;
    int age;

    ParaMetrisedConstructor(int id,String name,int age){

        System.out.println("Parametrised Construcor is Executed.......");
        this.id=id;
        this.name=name;
        this.age=age;
    }

    public static void main(String[] args) {
        ParaMetrisedConstructor c2=new ParaMetrisedConstructor(1,"Ram",22);
        System.out.println(c2.id+" "+c2.name+" "+c2.age);
        ParaMetrisedConstructor c3=new ParaMetrisedConstructor(2,"Pavan",22);
        System.out.println(c3.id+" "+c3.name+" "+c3.age);

    }
}
