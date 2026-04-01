package OopsJava;

interface Car {
    void Drive(int age,int ts);
}

 class LamdaExpression2 {
    public static void main(String[] args) {
        Car obj = (age,ts) -> {
            System.out.println("driving ..." + age + " " +  ts);
        };
        obj.Drive(10,20);
    }
}
