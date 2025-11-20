public class JiggleWords {
    public static void main(String[] args) {
        int n = 5;
        String ans = "";
        for(int i=0;i<n;i++){
            if(i % 2 == 0) ans += Character.toString(97+i);
            else ans = Character.toString(97+i)+ans;
        }
        System.out.println(ans);
    }
}