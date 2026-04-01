
// POLYMORPHISM :- same thing lies in different formats
class Aeroplane{
    public void takfoff(){
        System.out.println("Aeroplane Takeoff");
    }

    public void fly(){
        System.out.println("Aeroplane fly");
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

class fighterPlane extends Aeroplane{
    public void takfoff(){
        System.out.println("fighterPlane Takeoff");
    }

    public void fly(){
        System.out.println("fighterPlane fly");
    }
}

class Airport{
    public void Poly(Aeroplane ref){
        ref.fly();
        ref.takfoff();

        System.out.println("___________________________________");
    }
}

class Polimorphism{
    public static void main(String []args){
        Cargoplane cp = new Cargoplane();
         
        PassengerPlane pp = new PassengerPlane();

        fighterPlane fp = new fighterPlane();

        // Aeroplane ref;
        // ref=cp;          //parent class reference can store child class adress reference
        
        // ref.fly();          //basic idea about polymorphism
        // ref.takfoff();

        // System.out.println("------------------------");       
        // ref=pp;

        // ref.fly();
        // ref.takfoff();

        // cp.takfoff();     //normal call
        // cp.fly();

        // pp.takfoff();
        // pp.fly();

        // fp.takfoff();
        // fp.fly();

        Airport a = new Airport();
        a.Poly(cp);

        a.Poly(fp);

        a.Poly(pp);





       
    }
}

