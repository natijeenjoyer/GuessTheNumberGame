import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        int min, max, attempts = 0, guess = 0;
        min = 1;
        max = 100;

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.println("Welcome to 'Guess the Number' Game!");

        int num = random.nextInt(min, max + 1);

        while(guess != num){
            System.out.print("Your guess number: ");
            guess = scanner.nextInt();

            if(guess > num){
                System.out.println("The guess is BIGGER than number. Please, try again.");
            }
            else if(guess < num){
                System.out.println("The guess is LESS than number. Please, try again.");
            }

            attempts ++;
        }

        System.out.printf("Correct! The number is %d, you found out it in %d attempts.", num, attempts);
    }
}