import java.util.Arrays;

class removeConsonant{
     public static void main(String []args){
        String str = "Hello, have a good day";
        String str1 = str.replace("", "");
        String str2 = str1.toLowerCase();
        String finalStr = "";
        
        for(int i=0;i<str2.length();i++){
            if(str2.charAt(i)=='a' || str2.charAt(i)=='e'|| str2.charAt(i)=='i'|| str2.charAt(i)=='o'|| str2.charAt(i)=='u' ){
                finalStr+=str2.charAt(i);
            }else{
                continue;
            }
        }
        System.out.println(finalStr);
        


     }
}
