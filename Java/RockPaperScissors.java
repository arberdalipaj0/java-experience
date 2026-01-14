package JavaCourse;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        Random random=new Random();
        String playerChoice;
        String compChoice;
        String[] choices={"rock","paper","scissors"};
        System.out.println("Zgjidh: ");
        playerChoice=scanner.nextLine();
        if(!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) {
            System.out.println("Invalid!");
        }
        compChoice=choices[random.nextInt(3)];
        System.out.println("Zgjedhja e kompjuterit: "+compChoice);
        if(playerChoice.equals(compChoice)) {
            System.out.println("Draw.");
        }else if((playerChoice.equals("rock") && compChoice.equals("scissors")) || (playerChoice.equals("scissors") && compChoice.equals("paper")) || (playerChoice.equals("paper") && compChoice.equals("rock"))){
            System.out.println("You won.");
        }else{
            System.out.println("You lost.");
        }
    }
}
