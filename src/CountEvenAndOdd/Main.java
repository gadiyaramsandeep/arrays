package CountEvenAndOdd;

public class Main {
    public static void main(String[] args) {
        int[] arr = {2,4,6,8,3,5,7,9};
        int evenCount = 0, oddCount = 0;
        for(int num : arr) {
            if(num % 2 == 0) {
                evenCount++;
            }
            else {
                oddCount++;
            }
        }
        System.out.println("Even count: " + evenCount);
        System.out.println("Odd count: " + oddCount);
    }
}
