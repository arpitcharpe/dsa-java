package arrays;
// An array is monotonic if it is monotone increasing or monotone decreasing (strictly increasing or decreasing).
public class MonotonicArray {
    public boolean isMonotonic(int[] nums) {
        boolean inc = true;
        boolean dec = true;

        for(int i=1; i<nums.length; i++) {
            if(nums[i] > nums[i-1]) dec = false;
            if(nums[i] < nums[i-1]) inc = false;
        }

        return inc || dec;
    }
}
