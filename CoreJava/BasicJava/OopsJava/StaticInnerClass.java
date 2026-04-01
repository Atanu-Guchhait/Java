package OopsJava;

class A {
    public void show() {
        System.out.println("In show");
    }

    static class B {
        public void Display() {
            System.out.println("In Display");
        }
    }
}

class StaticInnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();
        A.B obj1 = new A.B();
        obj1.Display();
    }
}
