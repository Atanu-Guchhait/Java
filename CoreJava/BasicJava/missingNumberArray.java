public class missingNumberArray {
    public static void main(String []args){
        int arr[]={2,4,8,10};
       
        int sum=0,sum1=0;

        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
           
        }
        

        for(int i=1;i<=10;i++){
            sum1+=i;
        }
        System.out.println(sum1);
        System.out.println(sum);

        System.out.println(sum1-sum);
        
    }
}
