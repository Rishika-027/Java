package BeginnerProblems.BasicMath;

public class FindingMissingNum {
    public static void main(String[] args) {
        int[] arr = { 0, 1, 2, 4, 6 };
        for (int i = 0; i <= arr.length; i++) {
            boolean found = false;
            for (int j = 0; j < arr.length; j++) {
                if (arr[j] == i) {
                    found = true;
                }
            }
            if (!found) {
                int missingNum = i;
                System.out.println(missingNum);
            }
        }
    }
}
// Here, !found means NOT found.
// - If found = true, !found becomes false.=> then its block of code wont
// execute
// - If found = false, !found becomes true. => its block of code will execute