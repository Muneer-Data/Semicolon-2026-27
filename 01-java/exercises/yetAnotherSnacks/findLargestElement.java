public class findLargestElement {

    public static int findLargest(int[] arr) {
        int largest = arr [0];
        for (int chk = 1; chk < arr.length; chk++) {
            if (arr[chk] > largest) {
                largest = arr[chk];
            }
        }
        return largest;
    }
    public static void main(String[] args){
        int [] arr = {2, 6, 22, 18, 225};
        int result = findLargest(arr);
        System.out.println("The largest element is: " + result);
    }
}
