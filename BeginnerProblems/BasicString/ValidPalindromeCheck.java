
// Using ASCII values
package BeginnerProblems.BasicString;

public class ValidPalindromeCheck {
    public static void main(String[] args) {
        // String str = "mAdaM";
        // String str = "A women";
        String str = "race a car";
        int start = 0;// m
        int end = str.length() - 1;// M(4)

        boolean isValidPalin = true;

        while (start < end) {
            char leftChar = str.charAt(start);
            char rightChar = str.charAt(end);

            // checking character is alphanumeric or not
            if (!((leftChar >= 65 && leftChar <= 90) || (leftChar >= 97 && leftChar <= 122)
                    || (leftChar >= 48 && leftChar <= 57))) {
                start++;
                continue;
            }

            if (!((rightChar >= 65 && rightChar <= 90) || (rightChar >= 97 && rightChar <= 122)
                    || (rightChar >= 48 && rightChar <= 57))) {
                end--;
                continue;
            }

            // converting uppercase chars to lowercase chars
            if (leftChar >= 65 && leftChar <= 90) {
                leftChar = (char) (leftChar + 32);
            }

            if (rightChar >= 65 && rightChar <= 90) {
                rightChar = (char) (rightChar + 32);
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
