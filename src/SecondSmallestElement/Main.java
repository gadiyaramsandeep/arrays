package SecondSmallestElement;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,22,4,5,67,9};
        int firstsmallest = Integer.MAX_VALUE;
        int secondsmallest = Integer.MAX_VALUE;
        for(int num : arr) {
            if(num < firstsmallest) {
                secondsmallest = firstsmallest;
                firstsmallest = num;
            }
            if(num < secondsmallest && num != firstsmallest) {
                secondsmallest = num;
            }
        }
        System.out.println("Second smallest: " + secondsmallest);
    }

}
