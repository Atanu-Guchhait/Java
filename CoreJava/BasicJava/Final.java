 final class Animal{   //final class can not participate in inheritance
    final int age = 12;  //final variable can not be modify
    final public void sleep(){ 
        age = 13;
        System.out.println("Animal is sleeping ");
    }

}

class Tiger extends Animal{
    public void sleep(){  //But final class can not modify

    }
    
}
public class Final {

    public static void main(String []args){
        Tiger t = new Tiger();
        t.sleep();
    } 
}
