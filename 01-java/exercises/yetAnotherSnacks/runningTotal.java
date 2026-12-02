public class runningTotal {
    public static int calRunningTotal(int[] arr){
        int  total = 0;
        for(int cal = 0; cal < arr.length; cal++){
            total += arr[cal];
        }
        return total;
    }
    public static void main(String[] args){
        int[] arr = {2, 6, 22, 18, 225};
        int calculatedTotal = calRunningTotal(arr);
        System.out.println("the running total is: " + calculatedTotal);
    }
}