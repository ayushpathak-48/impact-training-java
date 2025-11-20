public class PrintSubstringsOfString {
    public static void main(String[] args) {
        String str = "abc";
        for(int i=0;i<str.length();i++){
            String temp = "";
            for (int j=i;j<str.length();j++){
                temp+=Character.toString(str.charAt(j));
                System.out.print(temp+" ");
            }
        }
    }
}
