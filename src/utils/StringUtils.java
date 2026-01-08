package utils;

public class StringUtils {
    public StringUtils() {
    }

    // Uppercase a string

    public static String toUpperCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toUpperCase();
    }

    // Lowercase a string

    public static String toLowerCase(String str) {
        if (str == null) {
            return null;
        }
        return str.toLowerCase();
    }

    // Reverse a string

    public static String reverseString(String str) {
        if (str == null) {
            return null;
        }
        return new StringBuilder(str).reverse().toString();
    }

    // Kiểm tra chuỗi có phải là số thuận nghịch
    public static boolean isPalindrome(String str) {
        if (str == null) {
            return false;
        }
        String cleanedStr = str.replaceAll("\\s+", "").toLowerCase();
        String reversedStr = reverseString(cleanedStr);
        return cleanedStr.equals(reversedStr);
    }
}
