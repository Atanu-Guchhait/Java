// Inheritted method means when the parents class method inherit to the child method without any change/modify
//Overridden method are those method which are modified in child class as per their needs
//specialized method are those method which are only in their own class not in parent class

class Aeroplane{
    public void takeOff(){
        System.out.println("Aeroplane is taking off");
    }

    public void Fly(){
        System.out.println("Aeroplane is flying");    //overridden Method before inherit
    }
}

class Cargoplane extends Aeroplane{
    public void Fly(){
        System.out.println("Cargoplane is flying");   //overRiding method after inherit
    }

    public void carryGoods(){
        System.out.println("Cargoplane carry goods");   //specialized mehod
    }
}

class passengerPlane extends Aeroplane{
    public void carryGoods(){
        System.out.println("passengerPlane carry passenger");
    }
}
public class inheritanceMethod {
    public static void main(String []args){
        Cargoplane obj = new Cargoplane();
        obj.Fly();
        obj.takeOff();

        passengerPlane obj1 = new passengerPlane();
        obj1.Fly();
        obj1.takeOff();

    }
}
