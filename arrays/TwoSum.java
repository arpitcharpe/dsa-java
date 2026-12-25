package arrays;
import java.util.HashMap;
import java.util.Map;

public class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++) {
            int rem = target - nums[i];
            if(map.containsKey(rem)) return new int[]{map.get(rem), i};
            else map.put(nums[i], i);
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        TwoSum ts = new TwoSum();
        int[] arr = {2,4,5,6,1,7};
        int[] test = ts.twoSum(arr, 9);
        System.out.println(test[0]+", "+test[1]);
    }
}
