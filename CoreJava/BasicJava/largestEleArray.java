public class largestEleArray {
    public static void main(String[] args) {
        int arr[]={12,23,34,56,78};
        int max = arr[0];

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }

        System.out.print("Largest number is " + max);
        
    }
}
