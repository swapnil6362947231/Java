package ClassANDObjects;

public class ClassAttribute {

   int id=10;
   String name="Kumar";
   int age=23;

    public static void main(String[] args) {


        ClassAttribute s1=new ClassAttribute();
        s1.id=1;
        s1.name="Swapnil";
        s1.age=20;

        System.out.println(s1.id+" "+s1.name+" "+ s1.age);


        ClassAttribute s2=new ClassAttribute();
        s2.id=2;s2.name="Ram";s2.age=23;
        System.out.println(s2.id+" "+s2.name+" "+s2.age);
    }
}
