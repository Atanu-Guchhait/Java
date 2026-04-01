interface A {
    void show();

    default void Details() {
        System.out.print("In Details"); // for using this we havae to make a class and call it
    }

    static void abc() {
        System.out.print("In abc");
    }
}

class B implements A {
    public void show() {
        System.out.println("IN show");
    }
}

class Interface4 {
    public static void main(String[] args) {
        A obj = new B();
        A.abc();
        obj.Details();
    }
}
//interface 3 types - functional Interface/single abstract class interface - Normal Interface - Markar interface


// markar interface does not have anything inside it > Types ? 1.cloneable, 2. serializable, 3.Remote
