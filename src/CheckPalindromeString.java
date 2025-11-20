public class CheckPalindromeString {
    public static void main(String[] args) {
        String str = "Was it a car or a cat I saw";
        int left = 0;
        int right = str.length() - 1;
        boolean isPalindrome = true;
        while (left <= right) {
            while (str.charAt(left) == ' ') left++;
            while (str.charAt(right) == ' ') right--;

            char charLeft = Character.toLowerCase(str.charAt(left));
            char charRight = Character.toLowerCase(str.charAt(right));

            if (charLeft != charRight) {
                isPalindrome = false;
                break;
            }
            left++;
            right--;
        }
        System.out.println(str + " is" + ((!isPalindrome ? " not" : "") + " Palindrome"));
    }
}
