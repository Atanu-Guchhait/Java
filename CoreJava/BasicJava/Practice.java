import java.util.Scanner;

class Demo {
    public static void main(String []args)
    {
        Scanner sc = new Scanner(System.in);
        
        String str1 = "Atanu";
        String str2 = "Atanu";
        
        String str3 = new String("Kuchu");
        String str4 = new String("Kuchu");
        
        
        
        System.out.println(str1==str2);

        System.out.println(str1.equals(str2));
        System.out.println(str3==str4);
        System.out.println(str3.equals(str4));
        System.out.println(str1.charAt(0));
        str1 = str1.replace("A","a");
        System.out.println(str1);
        System.out.println(str1.toUpperCase());
        System.out.println(str1.toLowerCase());
        System.out.println(str1+str2);
        System.out.println(str1.substring(1));
        System.out.println(str1.substring(1,3));
        System.out.println(str1.indexOf("a"));
        System.out.println(str1.lastIndexOf("a"));
       System.out.println(str1.concat(str3));

       StringBuilder sb = new StringBuilder("Atanu");
       System.out.println(sb.capacity());
       System.out.println(sb.append("HH"));
       System.out.println(sb.insert(0, 'm'));
       sb.ensureCapacity(100);
       System.out.println(sb.capacity());
       sb.trimToSize();
    }
}