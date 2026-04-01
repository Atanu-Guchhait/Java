class Demo1 {  //extends Object class if we do'nt extend it Manually
    public void show(){
        System.out.println("Demo1 class Method");
    }                                                    //Single level Inherirance
}

class Demo2 extends Demo1{

}

class Demo3 extends Demo2{
   
}                                                           //Multiple level Inheritance

class Demo4 extends Demo3{

}

class Demo5 extends Demo1{                                  // Multiple Inheritance are not allowed means one child can not have more than one parents,its also known as Dimond shape problem
                                                                
}

class Demo6 extends Demo1{

}

class Demo7 extends Demo1{

}



public class levelInheritance {
    public static void main(String []args){
        Demo2 obj = new Demo2();                         //single level Inheritance call
        obj.show();


        Demo4 obj1 = new Demo4();                         // Multiple level Inheritance
        obj1.show();


        Demo7 obj2 = new Demo7();                         // Hierarchical Inheritance
        obj2.show();

                                                        
    }
}


