package SmallestElement;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1,4,7,9,3,5,0};
        int small = arr[0];
        for(int num : arr) {
            if(num < small) {
                small = num;
            }
        }
        System.out.println("smallest: " + small);
    }
}
