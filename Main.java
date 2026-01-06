import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int number = rand.nextInt(20) + 1;
        int guess;
        boolean correct = false;

        System.out.println("I am thinking of a number between 1 and 20.");
        System.out.println("Can you guess what it is?");

        for (int i = 1; i <= 5; i++) {
            System.out.print("> ");
            guess = sc.nextInt();

            if (guess < number) {
                System.out.println("Your guess is low. Try again?");
            } else if (guess > number) {
                System.out.println("Your guess is high. Try again?");
            } else {
                System.out.println("Congratulation! You did it.");
                correct = true;
                break;
            }
        }

        if (!correct) {
            System.out.println("Sorry. The number was " + number + ".");
        }

        sc.close();
    }
}
