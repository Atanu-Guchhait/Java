import java.util.Scanner;

class Add{
    int real1;
    int real2;
    int img1;
    int img2;
 
     Add(int real1,int real2,int img1,int img2){
        this.real1=real1;
        this.real2=real2;
        this.img1=img1;
        this.img2=img2;
     }

    public void showResult(){
        int s = this.img1+this.img2;
        System.out.println(this.real1+this.real2 + " + i" + s );
    }
}
public class addComplex {
    public static void main(String []args){
        Scanner obj1 = new Scanner(System.in);

        System.out.println("Enter first no real part :");
        int r1 = obj1.nextInt();

        System.out.println("ENter first no img part : ");
        int img1 = obj1.nextInt();

        System.out.println("ENter second no real part : ");
        int r2= obj1.nextInt();

        System.out.println("ENter second no img part : ");
        int img2 = obj1.nextInt();


        Add obj = new Add(r1,r2,img1,img2);
        obj.showResult();
    

    }
}
