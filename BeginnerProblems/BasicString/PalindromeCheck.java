package BeginnerProblems.BasicString;

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String str = sc.nextLine();

        boolean isPalindrome = false;
        int start = 0;
        int end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) == str.charAt(end)) {
                isPalindrome = true;
            } else {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }
        System.out.println("isPalindrome " + isPalindrome);

    }

}
