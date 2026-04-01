package OopsJava;


interface Car{
    void Drive();
}

// class Maruti implements  Car{  
//     public void Drive(){
//         System.out.println("Car is Driving ");
//     }
// }
class AnonymousClass{
    public static void main(String []args){
        // Car obj = new Maruti();
        // obj.Drive();                   

        Car obj = new Car() {
            public void Drive(){
                System.out.println("Driving...");  //Anonymous class
            }
        };

        obj.Drive();
    }
}
