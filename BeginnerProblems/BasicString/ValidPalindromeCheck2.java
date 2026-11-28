
//Using Java inbuilt methods
package BeginnerProblems.BasicString;

public class ValidPalindromeCheck2 {
    public static void main(String[] args) {
        // String str = "maDAm";
        // String str = "A woMen";
        String str = "race a car";
        int start = 0;
        int end = str.length() - 1;

        boolean isValidPalin = true;
        while (start < end) {
            char leftChar = str.charAt(start);
            char rightChar = str.charAt(end);

            // checking character is alphanumeric or not
            if (!Character.isLetterOrDigit(leftChar)) {
                start++;
                continue;
            }

            if (!Character.isLetterOrDigit(rightChar)) {
                end--;
                continue;
            }

            if (Character.isUpperCase(leftChar) == true) {
                leftChar = Character.toLowerCase(leftChar);
            }

            if (Character.isLowerCase(rightChar) == true) {
                rightChar = Character.toLowerCase(rightChar);
            }

            if (leftChar != rightChar) {
                isValidPalin = false;
            }
            start++;
            end--;
        }
        System.out.println(isValidPalin);
    }
}
