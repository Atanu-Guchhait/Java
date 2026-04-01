// Abstract class is by default public  static final 
abstract class Aeroplane{
    abstract public void takfoff();

   abstract public void fly();   // Body implementation not done
     
   public void Show(){
    System.out.println("Aeroplane is landing ");
   }
}

class Cargoplane extends Aeroplane{
    public void takfoff(){
        System.out.println("Cargoplane Takeoff");
    }

    public void fly(){
        System.out.println("Cargoplane fly");
    }
}


class PassengerPlane extends Aeroplane{
    public void takfoff(){
        System.out.println("PassengerPlane Takeoff");
    }

    public void fly(){
        System.out.println("PassengerPlane fly");
    }
}

class Abstraction{
    public static void main(String []args){
        Cargoplane cp = new Cargoplane();
        cp.fly();
        cp.takfoff();
        cp.Show();

        PassengerPlane pp = new PassengerPlane();
        pp.fly();
        pp.takfoff();
        pp.Show();

        // Aeroplane ap = new Aeroplane();    // we can not create object With Abstract class because it is incomplete class

    }
}
