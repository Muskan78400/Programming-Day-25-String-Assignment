package String;

import java.util.*;

public class SplitStringOnInbuiltMethod {

//    public static void main(String[] args) {
//        String str = "Hello world Java";
//
//        List<String> list = Arrays.asList(str.split(" "));
//
//        System.out.println(list);
//        // Output: [Hello, world, Java]
//    }
    public static void main(String[] args) {
        String str = "Hello world Java";

        List<String> list = Arrays.asList(str.trim().split("\\s+"));

        System.out.println(list);
        // Output: [Hello, world, Java]
    }
}