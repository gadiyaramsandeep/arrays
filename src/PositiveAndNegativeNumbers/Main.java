package PositiveAndNegativeNumbers;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,-5,6,7,-8,9,10,-11,12,13,-14,15};
        int positiveCount = 0, negativeCount = 0;
        for(int num : arr) {
            if (num > 0) {
                positiveCount++;
            } else if (num < 0) {
                negativeCount++;
            }
        }
            System.out.println("Positive count: " + positiveCount);
            System.out.println("Negative count: " + negativeCount);
    }
}
