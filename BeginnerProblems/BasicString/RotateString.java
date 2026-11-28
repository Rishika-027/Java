package BeginnerProblems.BasicString;

public class RotateString {
    public static void main(String[] args) {
        String s = "abcde";
        // String goal = "cdeab";
        String goal = "deabcb";
        String completeString = s.concat(s);
        boolean isRotated = completeString.contains(goal);
        if (s.length() != goal.length()) {
            isRotated = false;
        }
        System.out.println(isRotated);
    }
}

// write is down in ur notes