package JavaCourse;

import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {
    public static void main(String[] args) {
        Random random=new Random();
        Scanner scanner=new Scanner(System.in);
        int guess;
        int attempts=0;
        int randomNumber=random.nextInt(100) +1;
        System.out.println("Gjej nje numer nga 1-100: ");
        do {
            System.out.println("Enter a guess:");
            guess=scanner.nextInt();
            attempts++;
            if(guess<randomNumber) {
                System.out.println("Too low");
            }else if(guess>randomNumber){
                System.out.println("Too high");
            }else{
                System.out.println("Correct!The number was: "+randomNumber);
                System.out.println("You took : "+attempts+" attempts");
            }
        }while(guess!=randomNumber);
    }
}
