package JavaCourse;

import java.util.Random;
import java.util.Scanner;

public class SlotMachinePROJECT {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int balance=200;
        int bet;
        int payout=0;
        String[] row;  //Do na mbaj simbolet(pakashum si 5 shtatat)
        System.out.println("Mirsevini ne Casino Taivani");
        System.out.println("Si Identifikoheni ju lutem?");
        System.out.println("Simbolet: 🍒🍉🍋🔔⭐");
        while(balance>0) {
            payout=0;
            System.out.println("Balanca: "+balance+" $");
            System.out.println("                           ");
            System.out.println("Hidh leket vlla: ");
            bet=scanner.nextInt();
            scanner.nextLine();
            if(bet>balance) {
                System.out.println("Smund te fusesh me shume lek sec ke");
                continue;
            }
            else if(bet<=0) {
                System.out.println("S mund te fusesh me pak leke se 0");
                continue;
            }else{
                balance=balance-bet;
            }
            System.out.println("Spinning....");
            System.out.println("           ");
            row=spinRow();
            for(int i=0;i<row.length;i++) {
                System.out.print(row[i]);
            }
            System.out.println("\n");
            if(row[0].equals(row[1]) && row[1].equals(row[2])) {
                switch (row[0]) {
                    case "🍒": payout = bet * 3; break;
                    case "🍉": payout = bet * 5; break;
                    case "🍋": payout = bet * 7; break;
                    case "🔔": payout = bet * 10; break;
                    case "⭐": payout = bet * 20; break;
                }
            }
            balance=balance+payout;
            System.out.println("Ju keni fituar: "+payout+" $");
        }
    }
    static String[] spinRow() {
        String[] symbols={"🍒","🍉","🍋","🔔","⭐"};
        String[] row=new String[3];
        Random random=new Random();
        for(int i=0;i<3;i++) {
            row[i]=symbols[random.nextInt(symbols.length)];
        }
        return row;
    }
}
