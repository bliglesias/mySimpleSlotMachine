import java.util.Random;
import java.util.Scanner;


public class SlotMachine {
    public static void main(String[] args){

        // JAVA SLOT MACHINE

        // DECLARE VARIABLES (kb meaning "keyboard")
        Scanner kb = new Scanner(System.in);
        int bet;
        int balance = 100;
        int payout;
        String[] row;
        String playAgain;

        //DISPLAY WELCOME MESSAGE
        System.out.println("=======================");
        System.out.println("Welcome to JavaSlots!");
        System.out.println("Symbols: ✔ 💖 🎁 🐴 🍙");
        System.out.println("=======================");

        //PLAY IF BALANCE > 0
        while(balance > 0){
            //ENTER BET AMOUNT
            System.out.println("Current balance: $" + balance);
            System.out.println("Place your bet amount: ");

            bet = kb.nextInt();
            kb.nextLine();

            //VERIFY BET > BALANCE
            if(bet > balance){
                System.out.println("Insufficient funds");
                continue;
            }
            //VERIFY BET > 0
            else if (bet <= 0) {
                System.out.println("bet must be greater than 0");
                continue;
            }
            else{
                balance -= bet;
                //System.out.println("New balance: " + balance); test complete 8/18/25
            }

            //SPIN ROW
            System.out.println("Spinning...");
            //Thread.sleep(250); // delay in spin
            row = spinRow();
            printRow(row);

            //GET PAYOUT
            payout = getPayout(row, bet);

            if(payout > 0){
                System.out.println("You won $" + payout);
                balance += payout;

            }
            else{
                System.out.println("Sorry you lost this round! :(");
            }

            //PLAY AGAIN;
            System.out.print("Play again? (Press Y/N");
            playAgain = kb.nextLine().toUpperCase();

            if(!playAgain.equals("Y")){
                break;
            }

        }

        kb.close();


    }// end main

    static String[] spinRow(){

        String[] symbols = {"✔", "💖", "🎁", "🐴", "🍙"};
        String[] row = new String[3];
        Random random = new Random();

        //symbols[random.nextInt(symbols.length)];

        for(int i =0; i < 3; i++){
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        return row;
    }
    static void printRow(String[] row){
        System.out.println(" " + String.join(" | ", row));

    }
    static int getPayout(String[] row, int bet){
        //return 0; // placeholder

        if(row[0].equals(row[1]) && (row[1].equals(row[2]))){
            return switch(row[0]){
                case "✔" -> bet * 3;
                case "💖" -> bet * 4;
                case "🎁" -> bet * 5;
                case "🐴 " -> bet * 10;
                case "🍙" -> bet * 100;
                default -> 0;
            };
        }
        else if(row[0].equals(row[1])){ // checks 1st and 2nd
            return switch(row[0]){
                case "✔" -> bet * 2;
                case "💖" -> bet * 3;
                case "🎁" -> bet * 4;
                case "🐴" -> bet * 5;
                case "🍙" -> bet * 10;
                default -> 0;
            };
        }
        else if(row[1].equals(row[2])){ // checks 2nd and 3rd
            return switch(row[2]){
                case "✔" -> bet * 2;
                case "💖" -> bet * 3;
                case "🎁" -> bet * 4;
                case "🐴" -> bet * 5;
                case "🍙" -> bet * 10;
                default -> 0;
            };
        }
        return 0;
    }

}
