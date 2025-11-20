public class checkValidIpAddress {
    public static void main(String[] args) {
        String str = "128.256.0.1";
        String[] arr = str.split("\\.");
        boolean isValid = true;

        for (int i = 0; i < arr.length; i++) {
            int num = Integer.parseInt(arr[i]);
            System.out.println(num);
            if(num > 255 || num < 0){
                isValid = false;
                break;
            }
        }
        System.out.println(isValid);
    }
}
