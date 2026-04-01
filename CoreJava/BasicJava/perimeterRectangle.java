import java.util.Scanner;

class perimeterRectangle{
    public static void main(String []args){
        Scanner obj = new Scanner(System.in);

        System.out.print("Enter length : ");
        int length = obj.nextInt();

        System.out.print("Enter width : ");
        int width = obj.nextInt();

        int perimeter = 2*(length+width);

        System.out.println("Perimeter of rectangle is "+ perimeter);


    }
}
