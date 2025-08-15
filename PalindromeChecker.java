public class PalindromeChecker {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java PalindromeChecker rader");
            return;
        }

        String word = args[0];
        
        boolean isPalindrome = true;
        int length = word.length();
        
        for (int i = 0; i < length / 2; i++) {
            if (word.charAt(i) != word.charAt(length - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is not a palindrome.");
        }
    }
}