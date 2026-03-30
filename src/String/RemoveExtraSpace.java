package String;

//Remove extra space between word in string , only one space should be present

public class RemoveExtraSpace {

    public static String removeSpaces(String str) {
        StringBuilder result = new StringBuilder();
        boolean spaceFound = false;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch != ' ') {
                result.append(ch);
                spaceFound = false;
            } else {
                if (!spaceFound) { // allow only one space
                    result.append(ch);
                    spaceFound = true;
                }
            }
        }

        return result.toString().trim(); // remove leading/trailing space
    }

    public static void main(String[] args) {
        String str = "  Hello    world   Java  ";
        System.out.println(removeSpaces(str));
        // Output: "Hello world Java"
    }
}
