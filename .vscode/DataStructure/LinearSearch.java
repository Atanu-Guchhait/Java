import java.util.Scanner;

class Search{
    public void search(int arr[],int searchEle){
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == searchEle) {
                System.out.println("Search element index is " + i);
                break;
            }else{
                if(i==arr.length-1){
                    System.out.println("Search element is not in Array");
                }
            }
        }
    }
}
public class LinearSearch {
    public static void main(String[] args) {
       Scanner obj = new Scanner(System.in);

       System.out.print("Enter search element :");
       int searchEle = obj.nextInt();

       int arr[] = {12,23,45,67,89};
       Search s = new Search();
       s.search(arr,searchEle);

       
    }
}
