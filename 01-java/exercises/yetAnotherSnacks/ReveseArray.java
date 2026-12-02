import java.util.Arrays;

public class ReveseArray {

    public static int[] ReverseArray(int[] array) {
        int left = 0;
        int right = array.length - 1;

        while (left < right) {
            int temp = array[left];
            array[left] = array[right];
            array[right] = temp;
            left++;
            right--;
        }
        return array;
    }

    public static void main(String[] args) {
        int[] result = ReverseArray(new int[] {2, 6, 22, 18, 225});
        System.out.println("the reversed array is: " + Arrays.toString(result));
    }
}