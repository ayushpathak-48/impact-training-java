import java.util.Map;
import java.util.HashMap;

public class DigitOccurenceCounter
{
    public static void main(String[] args) {
        Map<Integer,Integer> map = new HashMap<>();
        int[] arr = {1,3,3,2,12,4,5,6,3};
        for(int i=0;i<arr.length;i++){
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        for(Map.Entry<Integer,Integer> m:map.entrySet()){
            System.out.println(m.getKey()+ " is occured "+ m.getValue()+" times");
        }

    }
}
