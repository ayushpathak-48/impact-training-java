public class CountNumberOfWords {
    public static void main(String[] args) {
        int count = 1;
        String str = "   Hello  there     how are you  ";
        int left = 0;
        int right = str.length() - 1;
        boolean canCount = true;

        while (str.charAt(left) == ' ') {
            left++;
        }
        while (str.charAt(right) == ' ') {
            right--;
        }

        while (left < right) {
            if (str.charAt(left) == ' ') {
                if(canCount) count++;
                canCount = false;
            }else canCount = true;
            left++;
        }

        System.out.println("count : "+count);
    }
}
