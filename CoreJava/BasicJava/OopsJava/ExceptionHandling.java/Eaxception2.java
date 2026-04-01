// //nullPointerException - ArrayIndexOutOfBoundException - ArithmeticException
// public class Eaxception2 {
//     public static void main(String []args){
//         int num1 = 10;
//         int num2 = 0;
//         int result = 0;
//         int values[] = {1,2,3,4,5};
//         String str = null;

//         try{
//             result = num1/num2;
//             System.out.println(values[6]);
//             result = num1/str.length();
//         }
//         catch(ArithmeticException e){
//             System.out.println("Can not divide by zero " + e);
//         }
//         catch(ArrayIndexOutOfBoundsException e){
//             System.out.println("Last element is " + values[values.length-1]);
//             System.out.println("Stay your Limit " + e);
//         }
//         catch(NullPointerException e){
//             System.out.println("Can not divide by NULL " + e);
//         }
//         catch(Exception e){
//             System.out.println("Something went Wrong");
//         }

//         System.out.println("Result is " + result);
//         System.out.println("Operation Perform SucessFully");


//     }
// }
