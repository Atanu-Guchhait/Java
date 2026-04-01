package OopsJava;


interface Car{
    void Drive();
}
public class LamdaExpression {
    public static void main(String []args){
        Car obj = () -> {
            System.out.println("driving ...");
        };
        obj.Drive();
    }
}
