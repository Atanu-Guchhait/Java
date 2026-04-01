public class methodOverloading {

    public void add(int a,int b){
        System.out.println(a+b);
    }

    public void add(int a,int b,int c){
        System.out.println(a+b+c);
    }

    public void add(double a,double b){
        System.out.println(a+b);
    }

    //Automatic promotion in method overloading

    public void m1(byte a){
        System.out.println("Byte");
    }

    public void m1(short a){
        System.out.println("short");
    }

    // public void m1(int a){
    //     System.out.println("int");
    // }

    // public void m1(long a){
    //     System.out.println("long");
    // }

    // public void m1(float a){
    //     System.out.println("float");
    // }
    public void m1(double a){
        System.out.println("double");
    }
    // public void m1(char a){
    //     System.out.println("char");
    // }
    public static void main(String []args){
        methodOverloading obj = new methodOverloading();
        obj.add(2.3,2.6);
        obj.add(2,9,5);  // more than one different methods with same name

        //mehtod overloading operation call

        obj.m1('a');
    }
}
