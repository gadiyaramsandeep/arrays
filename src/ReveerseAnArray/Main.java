package ReveerseAnArray;

public class Main {
    public static void main(String[] args) {
        int[] arr = {123,432,543,674,112};
        System.out.print("Reversed array = ");
        for(int i = arr.length - 1; i >= 0; i--) {
            System.out.println(arr[i] + " ");
        }
        System.out.println();
    }
}
