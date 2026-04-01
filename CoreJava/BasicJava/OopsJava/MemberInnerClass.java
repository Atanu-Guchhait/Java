package OopsJava;

class A {
    public void show() {
        System.out.println("In show");
    }

    class B {
        public void Display() {
            System.out.println("In Display");
        }
    }
}

class memberInnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();
        A.B obj1 = obj.new B();
        obj1.Display();
    }
}
