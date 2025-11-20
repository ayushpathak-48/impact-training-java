public class ToggleCharCase {
    public static void main(String[] args) {
        String str = "helloWoRLd";
        String ans = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) > 96) {
                ans += Character.toString(str.charAt(i) - 'a' + 'A');
            } else {
                ans += Character.toString(str.charAt(i) - 'A' + 'a');
            }
        }
        System.out.println(ans);
    }
}
