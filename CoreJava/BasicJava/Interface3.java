interface A{
    void show();
}

interface C{
    void Details();
}

class B implements A,C{
    public void show(){
        System.out.println("Showing");
    }
    
    public void Details() {
        System.out.println("Detailing");
    }
}

class Interface3{
    public static void main(String[] args) {
        B obj = new B();
        obj.show();
        obj.Details();
    }
}
