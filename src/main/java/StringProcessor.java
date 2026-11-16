import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class StringProcessor {
    public static String multiplyString (String s, int n){
        if (n <0) {
            throw new IllegalArgumentException("N не может быть меньше нуля");
        }
        if (n == 0 || s == null || s.isEmpty()){
            return "";
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++){
            sb.append(s);
        }

        return sb.toString();
    }

    public static int countOccurrences (String text, String sub){
        if (sub == null || sub.isEmpty()){
            throw new IllegalArgumentException("Искомая строка не может быть пустой или NULL");
        }
        if (text == null || text.isEmpty()){
            return  0;
        }

        int count = 0;
        int index = 0;

        while ((index = text.indexOf(sub, index)) != -1){
            count++;
            index += sub.length();
        }
        return count;
    }

    public static String replaceNumber (String text){
        if (text == null || text.isEmpty()){
            return text;
        }

        return text.replace("1", "один")
                   .replace("2", "два")
                   .replace("3", "три");
    }

    public static void removeEverySecondChar(StringBuilder sb){
        if (sb == null){
            throw new IllegalArgumentException("StringBuilder не может быть null");
        }

        for (int i = 1; i < sb.length(); i++){
            sb.deleteCharAt(i);
        }
    }

    public static String reverseWords(String text) {
        if (text == null || text.trim().isEmpty()) {
            return text;
        }

        List<String> words = new ArrayList<>();
        int i = 0;
        int n = text.length();

        while (i < n) {
            if (text.charAt(i) != ' ') { // Нашли начало слова (не пробел)
                int start = i;
                while (i < n && text.charAt(i) != ' ') {
                    i++;
                }
                words.add(text.substring(start, i));
            } else {
                i++;
            }
        }

        Collections.reverse(words);

        StringBuilder sb = new StringBuilder();
        i = 0;
        int wordIndex = 0;

        while (i < n) {
            if (text.charAt(i) == ' ') {
                sb.append(' ');
                i++;
            } else {
                sb.append(words.get(wordIndex));
                wordIndex++;

                while (i < n && text.charAt(i) != ' ') {
                    i++;
                }
            }
        }

        return sb.toString();
    }


    public static String replaceHex(String text) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        StringBuilder sb = new StringBuilder();
        int i = 0;
        int n = text.length();

        while (i < n) {

            if (i + 1 < n && text.charAt(i) == '0' && (text.charAt(i + 1) == 'x' || text.charAt(i + 1) == 'X')) {

                int hexStart = i + 2;
                int hexEnd = hexStart;

                while (hexEnd < n && isHexDigit(text.charAt(hexEnd))) {
                    hexEnd++;
                }

                if (hexEnd > hexStart) {
                    String hexValue = text.substring(hexStart, hexEnd);

                    long decimal = Long.parseLong(hexValue, 16);
                    sb.append(decimal);

                    i = hexEnd;
                    continue;
                }
            }
            sb.append(text.charAt(i));
            i++;
        }

        return sb.toString();
    }

    private static boolean isHexDigit(char c) {
        return (c >= '0' && c <= '9') ||
                (c >= 'a' && c <= 'f') ||
                (c >= 'A' && c <= 'F');
    }
}
