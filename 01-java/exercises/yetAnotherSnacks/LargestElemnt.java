public class LargestElemnt{

    public static int findLargest(int[] arr) {

        int max = arr[0];
        for(int chk = 0; chk < arr.length; chk++){
            if (arr[chk] > max){
                max = arr[chk];
            }

        }
        return max;
    }


    public static void main(String[] args){
        int [] arr = {2, 6, 22, 18, 225};
        int result = findLargest(arr);
        System.out.println("the lergest element is: " + result);


    }
}