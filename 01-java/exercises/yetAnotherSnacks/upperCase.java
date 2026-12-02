import java.util.Scanner;

public class upperCase {
    public static String toUpperCase(String input) {
        return input.toUpperCase();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = input.nextLine();
        System.out.println("Original string: " + str + "\n");
        System.out.println("Uppercase string: " + toUpperCase(str));

    input.close();

    }

}

