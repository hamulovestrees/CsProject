package util;

public class Util {


    public static String toTitleCase(String str) {
        if (str == null) {


            return null;
        }

        String[] words = str.strip().split(" ");
        String result = "";

        for (int i = 0; i < words.length; i++) {
            String word = words[i];

            if (word.isEmpty()) {
                continue;
            }

            if (!result.isEmpty()) {
                result += " ";
            }

            result += word.substring(0, 1).toUpperCase() + word.substring(1).toLowerCase();
        }

        return result;
    }
}