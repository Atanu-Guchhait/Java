package OopsJava.GeeksForGeeksException;

interface A{
    int a = 10;
    void show();

    default void Details(){
        System.out.println("Hello Details");
    }
}

class B implements A{
    public void show(){
        System.out.println("Hello Demo");
    }
}

class RunTimeException{
    public static void main(String []args){
        System.out.println(A.a);
        A b = new B();
        b.show();
    }
}