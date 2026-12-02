package notaDettyDecember;

import java.util.Scanner;

public class Day01 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.print("Enter the number between 1 and 15 and to exit enter 22: ");
            int number = input.nextInt();

            if (number == 22) {
                System.out.println("Exiting..!.");
                break;
            }

            if (number < 1 || number > 15) {
                System.out.println("Please enter a number between 1 and 15.");
            } else {
                for (int star = 1; star <= number; star++) {
                    System.out.print("*");
                }
                System.out.println();
            }
        }

        input.close();
    }
}
    

