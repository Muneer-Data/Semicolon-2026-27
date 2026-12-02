import java.util.Arrays;

public class PrintEven {
    public static void Even(int[] numbers) {

        for (int index = 0; index < numbers.length; index++) {
            if (numbers[index] > numbers[0] && numbers[index] % 2 == 0) {
                System.out.println("the Even position array: " + numbers[index]);
            }
        }

    }   
    public static void main(String[] args){
        int[] num = {2, 6, 22, 18, 225};
        System.out.println("the Even position array: " + Arrays.toString(num));
    }
}
