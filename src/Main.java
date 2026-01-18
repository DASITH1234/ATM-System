import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ATMInterface op = new AtmImpliment();
        int atmNumber = 12345;
        int atmpin = 123;

        Scanner in = new Scanner(System.in);

        System.out.println("Welcome to ATM!");

        System.out.print("\nEnter ATM number: ");
        int atmnumber = in.nextInt();

        System.out.print("Enter Pin Number: ");
        int Atmpin = in.nextInt();

        if((atmNumber == atmnumber)&& (atmpin == Atmpin)){
            System.out.println("Validation Done.");
            while(true){
                System.out.print("\n 1. View Available Balance.\n 2. Withdraw Cash.\n 3. Deposit Cash.\n 4. View Mini Statement.\n 5. Exit.\n   ");
                System.out.print("\nEnter Your Choice: ");
                int num = in.nextInt();

                if(num == 1){
                    op.viewBalance();
                    System.out.println(" ");
                }
                else if(num == 2){
                    System.out.print("\nEnter Amount to Withdraw: ");
                    double withdrawAmount = in.nextDouble();
                    op.withdrawAmount(withdrawAmount);
                }
                else if(num == 3){
                    System.out.print("\nEnter Amount to Deposit: ");
                    double depositAmount = in.nextDouble();
                    op.depositAmount(depositAmount);
                }
                else if (num == 4) {
                    op.viewMiniStatement();
                    System.out.println("");
                }
                else if(num == 5){
                    System.out.println("Collect Your Card!\n Thank you for using ATM! ");
                    System.exit(0);
                }
                else{
                    System.out.println("Invalid Choice. Please Enter Correct Choice.");
                }
            }

        }
        else{
            System.out.println("Incorrect Atm number or Pin number!");
            System.exit(0);
        }


    }
}
