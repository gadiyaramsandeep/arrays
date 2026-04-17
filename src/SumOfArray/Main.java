package SumOfArray;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 5, 7, 6, 9};
        int sum = 0;
        for (int num : arr) {
            sum += num;
        }
        System.out.println("sum: " + sum);
    }
}
