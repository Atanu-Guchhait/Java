class Human{
    private String name;
    int age;

    Human(){
        System.out.println("Human class constructor");
    }

    public void Show(){
        age = 12;
        System.out.println("Student class Method");
        System.out.println(age);

    }
}

class Student extends Human{

    // Student(){
    //     super();    Behind the seen JVM create this
    // }
    public void Details(){
        System.out.println(age);
       
    }

}

class Inheritance{
    public static void main(String []args){
        Student obj = new Student();
        obj.Show();
        obj.Details();
    }
}
