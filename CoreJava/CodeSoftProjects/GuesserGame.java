import java.util.Scanner;
import java.util.Random;


public class GuesserGame 
{
    public static void main(String[] args) 
    {
        Scanner sc = new Scanner(System.in);
        Random r = new Random();

        int randomNumber = r.nextInt(100);
        System.out.println("Welcome to the Guesser game, You have only 3 chances to guess :");
        System.out.println("Guess a Number between 0-100");
        

        int count = 0;

        while(count<3)
        {
            int userGuess = sc.nextInt();
            if(userGuess ==  randomNumber)
            {
                System.out.println("Hurray, You have won the match");
                break;
            }
            else
            {
                if(userGuess<randomNumber)
                {
                    System.out.println("Too low, Try again !");
                }
                else
                {
                    System.out.println("Too High, Try again");
                }
                if(count==2)
                {
                    System.out.println("Oops, You loose the match");
                    break;
                }
            }
            count++;
        }




    }
}
