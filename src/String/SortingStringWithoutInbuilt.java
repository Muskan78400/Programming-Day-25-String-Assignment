package String;


public class SortingStringWithoutInbuilt {

    public static String sortString(String str) {
        char[] arr = str.toCharArray();

        // Bubble Sort
        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    // swap
                    char temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        return new String(arr);
    }

    public static void main(String[] args) {
        String str = "dcba";
        System.out.println(sortString(str)); // Output: abcd
    }
}