package API;
// standered Annotation
// FunctionalInterface,Override,Depricated,Inherited,Retention,Target,Document
@FunctionalInterface
// It means interface have single abstract method
interface Demo
{
    void show();
    // void see();
}

class Plane
{
    @Deprecated
    public void Fly()
    {
        System.out.println("Plane is Flying ..");
    }
}

class CargoPlane extends Plane
{
    @Override
    public void Fly()
    {
        System.out.println("CargoPlane is Flying...");
    }
}
public class Annotation 
{
    public static void main(String []args)
    {
        Plane p = new CargoPlane();
        p.Fly();

        Plane p1 = new Plane();
        p1.Fly();
    }
}
