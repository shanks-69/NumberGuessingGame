import java.util.Scanner;
import java.util.Random;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int numbertoguess = rand.nextInt(100) + 1;
        int guess = 0;
        int attempts = 0;

        System.out.println("welcome to number guessing game");
        System.out.println("guess a number between 1-100");

        while(guess != numbertoguess){
            System.out.println("Enter ur guess");
            guess = sc.nextInt();
            attempts++;

            if(guess < numbertoguess){
                System.out.println("too low try again");
            }else if (guess > numbertoguess){
                System.out.println("too high try again");

            }else {
                System.out.println("Correct guess!!!!");
            }



        }
        sc.close();
    }

}