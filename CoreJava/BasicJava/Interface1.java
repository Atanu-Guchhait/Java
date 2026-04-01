interface sum{
    int a = 4;  //public static final by default
    int b = 5;
    int sum = a+b;

    void show();  //public static
}

public class Interface1 {
    public static void main(String []args){
        System.out.print(sum.sum);
    }
}


// single class can implements multiple interface
// single interafce can extends multiple interface
