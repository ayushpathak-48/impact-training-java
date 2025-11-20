public class RemoveHashTag {
    public static void main(String[] args) {
        String str = "AccioJob#Hello#University##Placed";
        String ans = "";

        for(int i=0;i<str.length();i++){
            if(str.charAt(i) == '#')continue;
            ans+=Character.toString(str.charAt(i));
        }
        System.out.println(ans);
    }
}
