package String;


public class FindFirstNonRepeatingCharacterInString {

    public static char firstNonRepeating(String str) {
        int[] freq = new int[256]; // for ASCII

        // Step 1: count frequency
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }

        // Step 2: find first non-repeating
        for (int i = 0; i < str.length(); i++) {
            if (freq[str.charAt(i)] == 1) {
                return str.charAt(i);
            }
        }

        return '#'; // no non-repeating
    }

    public static void main(String[] args) {
        String str = "aabbcde";

        System.out.println(firstNonRepeating(str)); // Output: c
    }
}
