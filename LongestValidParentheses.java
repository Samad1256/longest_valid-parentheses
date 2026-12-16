public class LongestValidParentheses {

    public static int longestValid(String text) {
        int longest = 0;
        int opens = 0;
        int closes = 0;

        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == '(') {
                opens++;
            } else {
                closes++;
            }

            if (opens == closes) {
                longest = Math.max(longest, 2 * closes);
            } else if (closes > opens) {
                opens = 0;
                closes = 0;
            }
        }

        opens = 0;
        closes = 0;

        for (int i = text.length() - 1; i >= 0; i--) {
            if (text.charAt(i) == ')') {
                closes++;
            } else {
                opens++;
            }

            if (opens == closes) {
                longest = Math.max(longest, 2 * opens);
            } else if (opens > closes) {
                opens = 0;
                closes = 0;
            }
        }

        return longest;
    }

    public static void main(String[] args) {
        System.out.println(longestValid("(()"));
        System.out.println(longestValid(")()())"));
        System.out.println(longestValid(""));
    }
}
