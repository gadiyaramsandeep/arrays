package LargestElement;

public class Main {
    public static void main(String[] arrgs) {
        int[] arr = {33,5, 4, 69, 17, 27};
        int large = arr[0];
        for(int num : arr) {
            if(num > large) {
                large = num;
            }
        }
        System.out.println("large: " + large);
    }
}
