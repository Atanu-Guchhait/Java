import java.util.Scanner;

 class ATM 
{
    private static int balance = 10000;
    public static void Withdraw()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter withdraw amount :");
        int withDrawAmount = sc.nextInt();

        if(withDrawAmount<balance)
        {
            System.out.println(withDrawAmount + " amont will be withdrawed");
            balance -= withDrawAmount;
        }
        else
        {
            System.out.println("Insufficent Balance");
        }
       

    }

    public static void Deposit()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Deposit amount :");
        int DepositAmount = sc.nextInt();
        
        System.out.println(DepositAmount + " amont will be Deposit");
       balance+=DepositAmount;


    }

    public static void checkBalance()
    {
        
        System.out.println("Your Account balance is " + balance);
    }
    public static void main(String[] args) 
    {
        
        Scanner sc = new Scanner(System.in);
        int choice;
        do
        {
             System.out.println("Welcome To the ATM Machine :");
        System.out.println("Enter 1 > Withdraw");
        System.out.println("Enter 2 > Deposit");
        System.out.println("Enter 3 > Check Balance");
        System.out.println("Enter 4 > Exit ");
        choice = sc.nextInt();

        if(choice==1)
        {
            Withdraw();
        }
        else if(choice==2)
        {
            Deposit();
        }
        else  if(choice==3)
        {
            checkBalance();
        }
        else if(choice==4)
        {
            return;
        }
        else
        {
            System.out.println("Enter a valid Choice :");
        }
        }while(choice!=4);
       
      

        


    }
}
