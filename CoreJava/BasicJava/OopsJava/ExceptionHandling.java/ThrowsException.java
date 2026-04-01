//handling vs ducking Exception
class Demo {
    public void a() throws ArithmeticException {
        b();
    }//methos only throw

    public void b() throws ArithmeticException {
        c();

    }

    public void c() throws ArithmeticException {
        int num1 = 10;
        int num2 = 0;

        int res = num1 / num2;
        System.out.println("Result is " + res);

    }
}

class ThrowsException {
    public static void main(String[] args) {
        Demo obj = new Demo();
        try {
            obj.a();
        } catch (ArithmeticException e) {
            System.out.println("Can not Divide By zero");
        }
    }
}
