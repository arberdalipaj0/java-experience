package JavaCourse;

import java.util.Scanner;

public class QuizzGame {
    public static void main(String[] args) {
        String[] questions={"9 per dy dite pa frike eshte thene nga: ","Kush i ka lepire bythen dr.prof.asoc Hakik Pacit?","2 autogola ne nje ndeshje jane shenuar nga:  ","Kush ngeli ne Java?"};
        String[][] options={{"1. Orlen","2.Ermal","3.Daniel","4.Arber"},
                {"1. Mustaf","2. Halil","3. Fatbardh","4. Angjelos"},
                {"1. Danio","2. Collak","3. Kembor","4. Hyr"},
                {"1. AD","2. EK","3. DH","4. OH"}
        };
        Scanner scanner=new Scanner(System.in);
        int[] answers={3,2,1,3};
        int score=0;
        int guess;
        System.out.println("Miresevini ne Quizzin me te famshem te Arber Dalipit.");
        System.out.println("                                      ");
        for(int i=0;i<questions.length;i++) {
            System.out.println(questions[i]);
            for(String option:options[i]) {
                System.out.println(option);
            }
            System.out.println("Jepni pergjigjen tuaj: ");
            guess=scanner.nextInt();
            scanner.nextLine();
            if(guess==answers[i]) {
                System.out.println("Pergjigje e sakte.");
                score++;
            }else{
                System.out.println("Pergjigje e gabuar.");
            }
        }
        int prize=score * 100;
        System.out.println("Ju keni gjetur " +score+" pyetje te sakta nga 5");
        System.out.println("Cmimi qe keni fituar: "+prize+" $ kari");
    }
}
