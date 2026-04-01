package OopsJava;


interface Car {
        void Drive(int age);
    }

 class LamdaExpression1 {
    public static void main(String []args){
        Car obj = age  -> {
            System.out.println("driving ..." + age);
        };
        obj.Drive(10);
    }
}
