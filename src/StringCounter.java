public class StringCounter {
    public static void main(String[] args) {
        String str = "aabbbbeeeeffggg";
        int n = str.length();
        String ans = "";
        for (int i = 0; i < n; i++) {
            char c = str.charAt(i);
            int count = 0;
            while (i < n && str.charAt(i) == c) {
                count++;
                i++;
            }
            i--;
            ans += (Character.toString(c) + count);
        }
        System.out.print(ans);
    }
}