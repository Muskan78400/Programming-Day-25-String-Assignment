package String;

//manually traverse string , build words and store in list.


//Approach
//Use StringBuilder to form each word
//Traverse character by character
//When space comes → add word to list
//Handle last word separately

import java.util.*;

public class SplitStringWithoutInbuiltMethod {

    public static List<String> splitString(String str) {
        List<String> list = new ArrayList<>();
        StringBuilder word = new StringBuilder();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch != ' ') {
                word.append(ch);
            } else {
                if (word.length() > 0) { // avoid empty words
                    list.add(word.toString());
                    word.setLength(0); // reset
                }
            }
        }

        // add last word
        if (word.length() > 0) {
            list.add(word.toString());
        }

        return list;
    }

    public static void main(String[] args) {
        String str = "  Hello   world   Java  ";

        List<String> result = splitString(str);

        System.out.println(result);
        // Output: [Hello, world, Java]
    }
}



//One-liner for interview
//👉 “I manually parse the string using a StringBuilder and add words to list whenever I encounter a space.”
