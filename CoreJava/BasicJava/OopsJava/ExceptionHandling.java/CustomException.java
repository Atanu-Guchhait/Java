// import java.util.Scanner;
// //checked Exception - IO error, Syntac error
// //uncheck exception - ArrayIndexOutOfBoundsException,string...,

// class CompanyException extends Exception{
//     CompanyException(){

//     }
//     CompanyException(String s){
//         super(s);
//     }
// }
// class CustomException{
//     public static void main(String[] args) {
//         Scanner obj = new Scanner(System.in);

//         System.out.println("Enter a number : ");
//         int num1 = obj.nextInt();

//         System.out.println("Enter another number : ");
//         int num2 = obj.nextInt();

//         try{
//             if(num2<0){
//                 Exception e = new CompanyException("Negative number") ;
//                 throw e;
//             }
//             else{
//                 int result = num1/num2;
//                 System.out.println("Result is " + result);
//             }
//         }
//         catch(Exception e){
//             System.out.println("Enter a valid number " + e);
//         }


//     }
// }