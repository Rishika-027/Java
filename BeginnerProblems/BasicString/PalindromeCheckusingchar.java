package BeginnerProblems.BasicString;

import java.util.Scanner;

public class PalindromeCheckusingchar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] str = sc.nextLine().toCharArray();

        int left = 0;
        int right = str.length - 1;
        boolean isPalindrome = false;

        while (left < right) {
            if (str[left] != str[right]) {
                isPalindrome = false;
                break;
            } else {
                isPalindrome = true;
            }

            left++;
            right--;
        }
        System.out.println("isPalindrome: " + isPalindrome);

    }
}
