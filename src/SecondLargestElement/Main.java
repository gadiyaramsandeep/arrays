package SecondLargestElement;

public class Main {
    public static void main(String[] args) {
        int[] arr = {2,3,4,5,6,78,65};
        int firstLargest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;
        for(int num : arr) {
            if(num > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = num;
            }
            if(num > secondLargest && num != firstLargest ) {
                secondLargest = num;
            }
        }
        System.out.println("Second largest: " + secondLargest);
    }
}
