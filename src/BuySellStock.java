public class BuySellStock {
    public static void main(String[] args) {
        int[] arr = {3,2,6,5,0,3};
        int minEle = Integer.MAX_VALUE;
        int maxProfit = Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            minEle = Math.min(minEle,arr[i]);
            int profit = arr[i]-minEle;
            maxProfit = Math.max(maxProfit,profit);
        }
        System.out.print("maxProfit : "+maxProfit);
    }
}
