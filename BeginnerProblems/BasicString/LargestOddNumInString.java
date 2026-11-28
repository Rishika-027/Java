package BeginnerProblems.BasicString;

public class LargestOddNumInString {
    public static void main(String[] args) {
        // String str = "15284";
        String str = "354276904";
        int n = str.length();
        String largestNum = " ";

        for (int i = n - 1; i >= 0; i--) {
            if (str.charAt(i) % 2 != 0) {
                largestNum = str.substring(0, i + 1);
                break;
            } else {
                System.out.println();
            }
        }
        System.out.println(" '" + largestNum + "'" + " is a largest Number");
    }
}