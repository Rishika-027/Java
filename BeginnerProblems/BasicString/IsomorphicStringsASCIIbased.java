package BeginnerProblems.BasicString;

// ASCII values based
import java.util.Scanner;

public class IsomorphicStringsASCIIbased {
    public static boolean isIsomorphic(String s, String t) {

        boolean isIsomorphic = true;

        if (s.length() != t.length()) {
            isIsomorphic = false;
            return isIsomorphic;
        }

        int arr1[] = new int[256];
        int arr2[] = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char ch1 = s.charAt(i);
            char ch2 = t.charAt(i);

            if (arr1[ch1] != arr2[ch2]) { // this compares the occurance of each char in arr1 with its corresponding
                // char in arr2 eg:
                // ch1=e, ch2=a -> they were occured for the 1st time so the val is
                // arr1[ch1]=arr2[ch2]=0
                isIsomorphic = false;
                return isIsomorphic;
            }

            arr1[ch1] = i + 1;// this increments the occurance of char and arr1['e']-> this stores ASCII val
            // of 'e' as an index in arr1
            arr2[ch2] = i + 1;
        }
        return isIsomorphic;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a string: ");
        String s = sc.nextLine();
        System.out.println("Enter other string: ");
        String t = sc.nextLine();

        System.out.println("Is these strings are Isomorphic: " + isIsomorphic(s, t));
    }
}
