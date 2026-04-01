import java.util.Scanner;

class simpleInterestCal{
    public void simpleInterestCal(int principle,int rate,int time){
        int si = (principle*time*rate)/100;

        System.out.println(si);
    }
}

class simpleInterest{
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        simpleInterestCal obj1 = new simpleInterestCal();


        System.out.println("Enter principal : ");
        int principal = obj.nextInt();

        System.out.println("Enter time : ");
        int time = obj.nextInt();

        System.out.println("Enter rate : ");
        int rate = obj.nextInt();

        obj1.simpleInterestCal(principal, rate, time);

    }
}