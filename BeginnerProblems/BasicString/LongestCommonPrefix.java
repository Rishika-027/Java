package BeginnerProblems.BasicString;

public class LongestCommonPrefix {
    public static void main(String[] args) {
        // String str[] = { "flower", "flow", "flight" };
        String str[] = { "javasc", "javascript", "javas" };
        String commonPrefix = str[0];

        for (int i = 1; i < str.length; i++) {
            int j = 0;
            while (j < commonPrefix.length() && j < str[i].length()) {
                if (commonPrefix.charAt(j) == str[i].charAt(j)) {
                    j++;
                } else {
                    break;
                }
            }
            commonPrefix = commonPrefix.substring(0, j);
        }
        System.out.println(commonPrefix);
    }

}
