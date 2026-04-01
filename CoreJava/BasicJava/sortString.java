import java.util.Arrays;


public class sortString {
    public static void main(String []args){
        String str = "bca";
        char chArr[] = str.toCharArray();
        Arrays.sort(chArr);
        String str1= String.valueOf(chArr);

        System.out.println(str1);

    }
}
