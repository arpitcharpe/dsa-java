package arrays;

class RearrangeArrayBySign {
    public static int[] rearrangeArray(int[] nums) {
        int[] res = new int[nums.length];
        int pos = 0;
        int neg = 1;

        for(int i=0; i<nums.length; i++) {
            if(nums[i]>0) {
                res[pos] = nums[i];
                pos += 2;
            }
            else {
                res[neg] = nums[i];
                neg += 2;
            }
        }
        return res;
    }

    public static void main(String[] args) {
        int[] a = {-2,-3,-4,2,3,7,-9,6}; //constraint - 1 <= |nums[i]| <= 10^5

        int[] result = rearrangeArray(a);
        for(int num : result) {
            System.out.print(num+" ");
        }
    }
}