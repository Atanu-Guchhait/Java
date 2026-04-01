class Student{
    String name;
    int age;

    public Student(){
        System.out.println("Default constructor ");
        name = "Atanu";
        age = 21;
    }

    public Student(String name){
        this.name=name;
        age = 19;
    }

    public Student(String name,int age){
        this.name = name;
        this.age =age;
    }


    public void Details(){
        System.out.println(name);
        System.out.println(age);
    }

}

class constructorOverloading{
    public static void main(String []args){
        Student obj = new Student();
        obj.Details();

        Student obj1 = new Student("Atanu");
        obj1.Details();

        Student obj2 = new Student("kuchu",100);
        obj2.Details();
    }
}
