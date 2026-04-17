package checkTwoArraysAreEqual;

import java.util.Arrays;
public class Main {
    public static void main(String[] args) {
        int[] array1 = {1,3,4,6,7,9};
        int[] array2 = {3,5,68,9,0};
        if(Arrays.equals(array1,array2)) {
            System.out.println("Arrays are equal");
        } else {
            System.out.println("Arrays are not equal");
        }
    }
}
