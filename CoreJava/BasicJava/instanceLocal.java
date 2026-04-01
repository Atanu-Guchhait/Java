class instanceLocal{
    int i; //instance variable store into heap area   // for instance variable jvm shows a default value


    public void m1(){
        System.out.println(i);
    }
    public static void main(String []args){

        instanceLocal t = new instanceLocal();   //to use instance variable we need to initialized object/instance
        System.out.println(t.i);
        t.m1(); //method

        int i2 =20;  //local variable
        System.out.println(i2); //store in stack

        
    }
}
