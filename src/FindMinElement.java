import java.util.HashMap;
import java.util.Map;

public class FindMinElement {
    public static void main(String[] args) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int[] arr = {1, 5, 4, 1, 4, 1};
        
        for (int i = 0; i < arr.length; i++) {
            int val = map.getOrDefault(arr[i], 0);
            map.put(arr[i], val+1);
        }
        int minEle = -1;

        for(Map.Entry<Integer,Integer> ele:map.entrySet()){
            if(ele.getValue() == 1){
                minEle = ele.getKey();
            }
        }
        System.out.println("Min element "+ minEle);

    }
}
