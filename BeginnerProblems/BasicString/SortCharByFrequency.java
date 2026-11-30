package BeginnerProblems.BasicString;

public class SortCharByFrequency {
    public static void main(String[] args) {
        String s = "Aabb";
        int freq[] = new int[128];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch]++;
        }

        int maxFreq = 0;
        for (int i = 0; i < 128; i++) {
            if (freq[i] > maxFreq) {
                maxFreq = freq[i];
            }
        }

        StringBuilder sortedChar = new StringBuilder();

        while (maxFreq > 0) {
            for (int i = 0; i < 128; i++) {
                if (freq[i] == maxFreq) {
                    char ch = (char) i;
                    for (int j = 0; j < maxFreq; j++) {
                        sortedChar.append(ch);
                    }
                }
            }
            maxFreq--;
        }
        System.out.println(sortedChar);
    }
}
