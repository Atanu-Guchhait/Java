class Bank{
    String name;
    int acNumber;

    public void Details(){
        System.out.println(name + " " + acNumber);
    }
}

class Teacher{
    String name ;
    int age;

    public void show(){
        System.out.println(name + " " + age);
    }
}

public class objectCreation{
    public static void main(String []args){
        Bank obj = new Bank();
        obj.name="Kuchu";
        obj.acNumber=47723;

        obj.Details();

        Teacher obj1 = new Teacher();
        obj1.name="Atanu";
        obj1.age=19;
        obj1.show();

   }
}