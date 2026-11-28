package BeginnerProblems.BasicString;

import java.util.Arrays;

public class ReverseString {
    public static void main(String[] args) {
        int[] arr = { 3, 4, 8, 1, 2 };
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
