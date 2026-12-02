import java.util.Arrays;

public class Odd {
    public static boolean PrintOdds(int[] numbers) {

        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] > numbers[0] && numbers[index] % 2 != 0) {
                return true;
            }
        }

        return false;
    }   
    public static void main(String[] args){
        int[] num = {2, 6, 22, 18, 225};
        System.out.println("the Odd position array: " + Arrays.toString(num));
    }
}
