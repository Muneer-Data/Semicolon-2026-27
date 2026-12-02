import java.util.Arrays;

public class countOccurrences {

    public static void Elements(int arr[], int target) {
        int occur = 0;
        for(int chk = 0; chk < arr.length; chk++){
            if(arr[chk] == target){
                occur++;
            }
        }
        System.out.println("the number of occurrences of " + target + " is: " + occur);
    }
    public static void main (String[] args) {
        int[] target = {2, 6, 22, 22, 18, 18, 225};
        System.out.println("the target array is: " + Arrays.toString(target));
        Elements(target, 1);
    }
}