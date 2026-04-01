// interface is use to make design, interface class is public static final
interface  computer{
    void compileCode(); //interface mmethod public abstract
    ///interface variable public static final
    //we can not make object interface
}
class Laptop implements computer{
    public void compileCode(){
        System.out.println("Code is compiling");
    }
}

class Desktop implements computer {
    public void compileCode() {
        System.out.println("Code is compiling, faster");
    }
}
class Developer{
    
    public void buildApp(computer obj){
        System.out.println("App is Building ");
        obj.compileCode();
        
    }
}

class Interface2{
    public static void main(String []args){
        computer obj = new Desktop(); // we cannot make object of abstract class , so we just here create reference of abstract class,but object of another class
        Developer dev = new Developer();
        dev.buildApp(obj);
    }
}
