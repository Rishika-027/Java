package BeginnerProblems.BasicString;

import java.util.Scanner;

public class ValidAnagram {
    public static void main(String[] args) {
        // String s = "anagram";
        // String t = "nagaram";
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine();

        System.out.println("Enter another string: ");
        String t = sc.nextLine();
        boolean isValid = true;

        int freq[] = new int[26];

        if (s.length() != t.length()) {
            isValid = false;
        }

        // Incrementing the frequency of each character in string s
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++;
        }

        // Decrementing the frequency of each character in string t
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i) - 'a']--;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] != 0) {
                isValid = false;
            }
        }
        System.out.println("Is it a Valid Anagram: " + isValid);
    }
}
